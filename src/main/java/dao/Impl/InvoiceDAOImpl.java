package dao.impl;

import dao.CrudUtil;
import dao.custom.InvoiceDAO;
import entity.Invoice;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InvoiceDAOImpl implements InvoiceDAO {

    @Override
    public boolean save(Invoice invoice) throws SQLException {
        return CrudUtil.execute(
            "INSERT INTO Invoice (invoice_id, service_id, item_id) VALUES (?,?,?)",
            invoice.getInvoiceId(), invoice.getServiceId(), invoice.getItemId());
    }

    @Override
    public boolean update(Invoice invoice) throws SQLException {
        return CrudUtil.execute(
            "UPDATE Invoice SET service_id=?, item_id=? WHERE invoice_id=?",
            invoice.getServiceId(), invoice.getItemId(), invoice.getInvoiceId());
    }

    @Override
    public boolean delete(Integer id) throws SQLException {
        return CrudUtil.execute("DELETE FROM Invoice WHERE invoice_id=?", id);
    }

    @Override
    public Invoice search(Integer id) throws SQLException {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Invoice WHERE invoice_id=?", id);
        if (rs.next()) {
            return new Invoice(
                rs.getInt("invoice_id"),
                rs.getInt("service_id"),
                rs.getInt("item_id"),
                rs.getDate("invoice_date")
            );
        }
        return null;
    }

    @Override
    public List<Invoice> getAll() throws SQLException {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Invoice ORDER BY invoice_id DESC");
        List<Invoice> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new Invoice(
                rs.getInt("invoice_id"),
                rs.getInt("service_id"),
                rs.getInt("item_id"),
                rs.getDate("invoice_date")
            ));
        }
        return list;
    }

    @Override
    public boolean isServiceInvoiced(int serviceId) throws SQLException {
        ResultSet rs = CrudUtil.executeQuery("SELECT invoice_id FROM Invoice WHERE service_id = ?", serviceId);
        return rs.next();
    }
}
