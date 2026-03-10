package dao.impl;

import dao.CrudUtil;
import dao.custom.UserDAO;
import entity.User;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserDAOImpl implements UserDAO {

    @Override
    public boolean checkCredentials(String username, String password) throws Exception {
        ResultSet rs = CrudUtil.executeQuery(
            "SELECT * FROM User WHERE user_name = ? AND user_password = ?",
            username,
            password
        );
        return rs.next();
    }

    @Override
    public boolean save(User user) throws Exception {
        return CrudUtil.execute(
            "INSERT INTO User (user_id, user_name, user_mobile, user_email, user_role, user_password) VALUES (?, ?, ?, ?, ?, ?)",
            user.getUserId(),
            user.getUserName(),
            user.getUserMobile(),
            user.getUserEmail(),
            user.getUserRole(),
            user.getUserPassword()
        );
    }

    @Override
    public boolean update(User user) throws Exception {
        return CrudUtil.execute(
            "UPDATE User SET user_name=?, user_mobile=?, user_email=?, user_role=?, user_password=? WHERE user_id=?",
            user.getUserName(),
            user.getUserMobile(),
            user.getUserEmail(),
            user.getUserRole(),
            user.getUserPassword(),
            user.getUserId()
        );
    }

    @Override
    public boolean delete(Integer id) throws Exception {
        return CrudUtil.execute("DELETE FROM User WHERE user_id = ?", id);
    }

    @Override
    public User search(Integer id) throws Exception {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM User WHERE user_id = ?", id);
        if (rs.next()) {
            return new User(
                rs.getInt("user_id"),
                rs.getString("user_name"),
                rs.getString("user_mobile"),
                rs.getString("user_email"),
                rs.getString("user_role"),
                rs.getString("user_password")
            );
        }
        return null;
    }

    @Override
    public List<User> getAll() throws Exception {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM User");
        List<User> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new User(
                rs.getInt("user_id"),
                rs.getString("user_name"),
                rs.getString("user_mobile"),
                rs.getString("user_email"),
                rs.getString("user_role"),
                rs.getString("user_password")
            ));
        }
        return list;
    }
}
