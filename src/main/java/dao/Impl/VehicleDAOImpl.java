package dao.impl;

import dao.CrudUtil;
import dao.custom.VehicleDAO;
import entity.Vehicle;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VehicleDAOImpl implements VehicleDAO {

    @Override
    public boolean save(Vehicle vehicle) throws SQLException {
        return CrudUtil.execute(
            "INSERT INTO Vehicle (car_num, car_model, car_company, manufactured_year, customer_id) VALUES (?,?,?,?,?)",
            vehicle.getCarNum(),
            vehicle.getCarModel(),
            vehicle.getCarCompany(),
            vehicle.getManufacturedYear(),
            vehicle.getCustomerId()
        );
    }

    @Override
    public boolean update(Vehicle vehicle) throws SQLException {
        return CrudUtil.execute(
            "UPDATE Vehicle SET car_num=?, car_model=?, car_company=?, manufactured_year=?, customer_id=? WHERE car_id=?",
            vehicle.getCarNum(),
            vehicle.getCarModel(),
            vehicle.getCarCompany(),
            vehicle.getManufacturedYear(),
            vehicle.getCustomerId(),
            vehicle.getCarId()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return CrudUtil.execute("DELETE FROM Vehicle WHERE car_id=?", Integer.parseInt(id));
    }

    @Override
    public Vehicle search(String id) throws SQLException {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Vehicle WHERE car_id=?", Integer.parseInt(id));
        if (rs.next()) {
            return new Vehicle(
                rs.getInt("car_id"),
                rs.getString("car_num"),
                rs.getString("car_model"),
                rs.getString("car_company"),
                rs.getString("manufactured_year"),
                rs.getInt("customer_id")
            );
        }
        return null;
    }

    @Override
    public List<Vehicle> getAll() throws SQLException {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Vehicle ORDER BY car_id DESC");
        List<Vehicle> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new Vehicle(
                rs.getInt("car_id"),
                rs.getString("car_num"),
                rs.getString("car_model"),
                rs.getString("car_company"),
                rs.getString("manufactured_year"),
                rs.getInt("customer_id")
            ));
        }
        return list;
    }
}
