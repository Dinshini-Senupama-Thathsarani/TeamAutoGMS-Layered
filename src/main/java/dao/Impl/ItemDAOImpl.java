package dao.impl;

import dao.CrudUtil;
import dao.custom.ItemDAO;
import entity.Item;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ItemDAOImpl implements ItemDAO {

    @Override
    public boolean save(Item item) throws SQLException {
        return CrudUtil.execute(
            "INSERT INTO Item (item_name, item_model, item_color, item_year, item_quantity, item_price, category_id) VALUES (?,?,?,?,?,?,?)",
            item.getItemName(), item.getItemModel(), item.getItemColor(),
            item.getItemYear(), item.getItemQuantity(), item.getItemPrice(), item.getCategoryId());
    }

    @Override
    public boolean update(Item item) throws SQLException {
        return CrudUtil.execute(
            "UPDATE Item SET item_name=?, item_model=?, item_color=?, item_year=?, item_quantity=?, item_price=?, category_id=? WHERE item_id=?",
            item.getItemName(), item.getItemModel(), item.getItemColor(),
            item.getItemYear(), item.getItemQuantity(), item.getItemPrice(),
            item.getCategoryId(), item.getItemId());
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return CrudUtil.execute("DELETE FROM Item WHERE item_id=?", Integer.parseInt(id));
    }

    @Override
    public Item search(String id) throws SQLException {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Item WHERE item_id=?", Integer.parseInt(id));
        return rs.next() ? mapToEntity(rs) : null;
    }

    @Override
    public List<Item> getAll() throws SQLException {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Item ORDER BY item_id DESC");
        List<Item> list = new ArrayList<>();
        while (rs.next()) list.add(mapToEntity(rs));
        return list;
    }

    @Override
    public List<Integer> getAllCategoryIds() throws SQLException {
        ResultSet rs = CrudUtil.executeQuery("SELECT category_id FROM Category");
        List<Integer> ids = new ArrayList<>();
        while (rs.next()) ids.add(rs.getInt(1));
        return ids;
    }

    private Item mapToEntity(ResultSet rs) throws SQLException {
        return new Item(rs.getInt("item_id"), rs.getString("item_name"), rs.getString("item_model"),
            rs.getString("item_color"), rs.getInt("item_year"), rs.getInt("item_quantity"),
            rs.getDouble("item_price"), rs.getInt("category_id"));
    }
}
