package BO.impl;

import BO.custom.UserBO;
import dao.DAOFactory;
import dao.custom.UserDAO;
import dto.UserDTO;
import entity.User;
import java.util.ArrayList;
import java.util.List;

public class UserBOImpl implements UserBO {

    private final UserDAO userDAO =
            (UserDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.USER);

    @Override
    public boolean checkCredentials(String username, String password) throws Exception {
        return userDAO.checkCredentials(username, password);
    }

    @Override
    public boolean saveUser(UserDTO dto) throws Exception {
        return userDAO.save(new User(dto.getUserId(), dto.getUserName(), dto.getUserMobile(),
                dto.getUserEmail(), dto.getUserRole(), dto.getUserPassword()));
    }

    @Override
    public boolean updateUser(UserDTO dto) throws Exception {
        return userDAO.update(new User(dto.getUserId(), dto.getUserName(), dto.getUserMobile(),
                dto.getUserEmail(), dto.getUserRole(), dto.getUserPassword()));
    }

    @Override
    public boolean deleteUser(int id) throws Exception {
        return userDAO.delete(id);
    }

    @Override
    public UserDTO searchUser(int id) throws Exception {
        User u = userDAO.search(id);
        if (u == null) return null;
        return new UserDTO(u.getUserId(), u.getUserName(), u.getUserMobile(),
                u.getUserEmail(), u.getUserRole(), u.getUserPassword());
    }

    @Override
    public List<UserDTO> getAllUsers() throws Exception {
        List<UserDTO> dtoList = new ArrayList<>();
        for (User u : userDAO.getAll())
            dtoList.add(new UserDTO(u.getUserId(), u.getUserName(), u.getUserMobile(),
                    u.getUserEmail(), u.getUserRole(), u.getUserPassword()));
        return dtoList;
    }
}
