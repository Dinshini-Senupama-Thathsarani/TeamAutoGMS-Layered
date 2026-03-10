package BO.custom;

import BO.SuperBO;
import dto.UserDTO;
import java.util.List;

public interface UserBO extends SuperBO {
    boolean checkCredentials(String username, String password) throws Exception;
    boolean saveUser(UserDTO dto) throws Exception;
    boolean updateUser(UserDTO dto) throws Exception;
    boolean deleteUser(int id) throws Exception;
    UserDTO searchUser(int id) throws Exception;
    List<UserDTO> getAllUsers() throws Exception;
}
