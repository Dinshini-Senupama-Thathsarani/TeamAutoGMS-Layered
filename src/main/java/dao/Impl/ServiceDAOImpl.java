package dao.impl;

import dao.CrudUtil;
import dao.custom.ServiceDAO;
import entity.Service;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lk.ijse.teamautogms.db.DBConnection;

public class ServiceDAOImpl implements ServiceDAO {

    @Override
    public boolean saveServiceWithTransaction(Service service, int usedQty) throws Exception {
        Connection connection = DBConnection.getInstance().getConnection();
        try {
            connection.setAutoCommit(false);

            PreparedStatement pstmService = connection.prepareStatement(
                "INSERT INTO Service (service_type, service_desc, service_status, car_id, user_id, start_date, end_date, estimated_completion, item_id) VALUES (?,?,?,?,?,?,?,?,?)");
            pstmService.setString(1, service.getServiceType());
            pstmService.setString(2, service.getServiceDesc());
            pstmService.setString(3, service.getServiceStatus());
            pstmService.setInt(4, service.getCarId());
            pstmService.setInt(5, service.getUserId());
            pstmService.setObject(6, service.getStartDate());
            pstmService.setObject(7, service.getEndDate());
            pstmService.setObject(8, service.getEstimatedCompletion());
            pstmService.setInt(9, service.getItemId());

            boolean isServiceSaved = pstmService.executeUpdate() > 0;

            if (isServiceSaved) {
                PreparedStatement pstmItem = connection.prepareStatement(
                    "UPDATE Item SET item_quantity = item_quantity - ? WHERE item_id = ?");
                pstmItem.setInt(1, usedQty);
                pstmItem.setInt(2, service.getItemId());

                if (pstmItem.executeUpdate() > 0) {
                    connection.commit();
                    return true;
                }
            }
            connection.rollback();
            return false;
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    @Override
    public boolean save(Service service) throws SQLException {
        return CrudUtil.execute(
            "INSERT INTO Service (service_type, service_desc, service_status, car_id, user_id, start_date, end_date, estimated_completion, item_id) VALUES (?,?,?,?,?,?,?,?,?)",
            service.getServiceType(), service.getServiceDesc(), service.getServiceStatus(),
            service.getCarId(), service.getUserId(), service.getStartDate(),
            service.getEndDate(), service.getEstimatedCompletion(), service.getItemId());
    }

    @Override
    public boolean update(Service service) throws SQLException {
        return CrudUtil.execute(
            "UPDATE Service SET service_type=?, service_desc=?, service_status=?, car_id=?, user_id=?, start_date=?, end_date=?, estimated_completion=?, item_id=? WHERE service_id=?",
            service.getServiceType(), service.getServiceDesc(), service.getServiceStatus(),
            service.getCarId(), service.getUserId(), service.getStartDate(),
            service.getEndDate(), service.getEstimatedCompletion(), service.getItemId(),
            service.getServiceId());
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return CrudUtil.execute("DELETE FROM Service WHERE service_id=?", Integer.parseInt(id));
    }

    @Override
    public Service search(String id) throws SQLException {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Service WHERE service_id=?", Integer.parseInt(id));
        return rs.next() ? mapToEntity(rs) : null;
    }

    @Override
    public List<Service> getAll() throws SQLException {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Service ORDER BY service_id DESC");
        List<Service> list = new ArrayList<>();
        while (rs.next()) list.add(mapToEntity(rs));
        return list;
    }

    private Service mapToEntity(ResultSet rs) throws SQLException {
        LocalDate start = rs.getDate("start_date") != null ? rs.getDate("start_date").toLocalDate() : null;
        LocalDate end   = rs.getDate("end_date")   != null ? rs.getDate("end_date").toLocalDate()   : null;
        LocalDate est   = rs.getDate("estimated_completion") != null ? rs.getDate("estimated_completion").toLocalDate() : null;
        return new Service(rs.getInt("service_id"), rs.getString("service_type"),
            rs.getString("service_desc"), rs.getString("service_status"),
            rs.getInt("car_id"), rs.getInt("user_id"), start, end, est, rs.getInt("item_id"));
    }
}
