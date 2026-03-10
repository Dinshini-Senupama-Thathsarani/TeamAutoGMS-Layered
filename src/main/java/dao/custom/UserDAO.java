package dao.custom;

import dao.CrudDAO;
import entity.User;

public interface UserDAO extends CrudDAO<User, Integer> {
    // checkCredentials is User-specific so we declare it here
    boolean checkCredentials(String username, String password) throws Exception;
}
