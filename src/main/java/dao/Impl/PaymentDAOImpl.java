package dao.impl;

import dao.CrudUtil;
import dao.custom.PaymentDAO;
import entity.Payment;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAOImpl implements PaymentDAO {

    @Override
    public boolean save(Payment payment) throws SQLException {
        return CrudUtil.execute(
            "INSERT INTO Payment (payment_id, invoice_id, payment_date, payment_method, amount, payment_status) VALUES (?,?,?,?,?,?)",
            payment.getPaymentId(), payment.getInvoiceId(), payment.getPaymentDate(),
            payment.getPaymentMethod(), payment.getAmount(), payment.getPaymentStatus());
    }

    @Override
    public boolean update(Payment payment) throws SQLException {
        return CrudUtil.execute(
            "UPDATE Payment SET invoice_id=?, payment_date=?, payment_method=?, amount=?, payment_status=? WHERE payment_id=?",
            payment.getInvoiceId(), payment.getPaymentDate(), payment.getPaymentMethod(),
            payment.getAmount(), payment.getPaymentStatus(), payment.getPaymentId());
    }

    @Override
    public boolean delete(Integer id) throws SQLException {
        return CrudUtil.execute("DELETE FROM Payment WHERE payment_id=?", id);
    }

    @Override
    public Payment search(Integer id) throws SQLException {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Payment WHERE payment_id=?", id);
        return rs.next() ? mapToEntity(rs) : null;
    }

    @Override
    public List<Payment> getAll() throws SQLException {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Payment ORDER BY payment_id DESC");
        List<Payment> list = new ArrayList<>();
        while (rs.next()) list.add(mapToEntity(rs));
        return list;
    }

    private Payment mapToEntity(ResultSet rs) throws SQLException {
        return new Payment(
            rs.getInt("payment_id"), rs.getInt("invoice_id"),
            rs.getDate("payment_date"), rs.getString("payment_method"),
            rs.getDouble("amount"), rs.getString("payment_status"));
    }
}
