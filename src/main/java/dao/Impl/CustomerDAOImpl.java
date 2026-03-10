package dao.impl;

import dao.custom.CustomerDAO;
import dao.CrudUtil;
import entity.Customer;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAOImpl implements CustomerDAO {

    @Override
    public boolean save(Customer customer) throws SQLException {
        return CrudUtil.execute(
                "INSERT INTO Customer (customer_name, customer_mobile, customer_email, customer_address) VALUES (?,?,?,?)",
                customer.getName(),
                customer.getMobile(),
                customer.getEmail(),
                customer.getAddress()
        );
    }

    @Override
    public boolean update(Customer customer) throws SQLException {
        return CrudUtil.execute(
                "UPDATE Customer SET customer_name=?, customer_mobile=?, customer_email=?, customer_address=? WHERE customer_id=?",
                customer.getName(),
                customer.getMobile(),
                customer.getEmail(),
                customer.getAddress(),
                customer.getId()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return CrudUtil.execute(
                "DELETE FROM Customer WHERE customer_id=?",
                Integer.parseInt(id)
        );
    }

    @Override
    public Customer search(String id) throws SQLException {
        ResultSet rs = CrudUtil.executeQuery(
                "SELECT * FROM Customer WHERE customer_id=?",
                Integer.parseInt(id)
        );
        if (rs.next()) {
            return new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("customer_name"),
                    rs.getString("customer_mobile"),
                    rs.getString("customer_email"),
                    rs.getString("customer_address")
            );
        }
        return null;
    }

    @Override
    public List<Customer> getAll() throws SQLException {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Customer ORDER BY customer_id DESC");
        List<Customer> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("customer_name"),
                    rs.getString("customer_mobile"),
                    rs.getString("customer_email"),
                    rs.getString("customer_address")
            ));
        }
        return list;
    }
}
