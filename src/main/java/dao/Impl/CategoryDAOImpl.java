package dao.impl;

import dao.CrudUtil;
import dao.custom.CategoryDAO;
import entity.Category;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAOImpl implements CategoryDAO {

    @Override
    public boolean save(Category category) throws SQLException {
        return CrudUtil.execute("INSERT INTO Category (category_name) VALUES (?)", category.getCategoryName());
    }

    @Override
    public boolean update(Category category) throws SQLException {
        return CrudUtil.execute("UPDATE Category SET category_name=? WHERE category_id=?",
            category.getCategoryName(), category.getCategoryId());
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return CrudUtil.execute("DELETE FROM Category WHERE category_id=?", id);
    }

    @Override
    public Category search(String id) throws SQLException {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Category WHERE category_id=?", id);
        return rs.next() ? new Category(rs.getInt(1), rs.getString(2)) : null;
    }

    @Override
    public List<Category> getAll() throws SQLException {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Category");
        List<Category> list = new ArrayList<>();
        while (rs.next()) list.add(new Category(rs.getInt(1), rs.getString(2)));
        return list;
    }
}
