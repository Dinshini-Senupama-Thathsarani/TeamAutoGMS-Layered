package lk.ijse.teamautogms.layered.controller;

import BO.BOFactory;
import BO.custom.UserBO;
import dto.UserDTO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class UserController implements Initializable {

    @FXML
    private TextField userIdField, userNameField, userPasswordField, userRoleField, userMobileField, userEmailField;

    @FXML
    private TableView<UserDTO> tblUser;

    @FXML
    private TableColumn<UserDTO, Integer> colUserId;

    @FXML
    private TableColumn<UserDTO, String> colUserName, colUserPassword, colUserRole, colUserMobile, colUserEmail;

    // ← Replaced: new UserModel()  with  BOFactory
    private final UserBO userBO =
            (UserBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.USER);

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colUserId.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("userId"));
        colUserName.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("userName"));
        colUserPassword.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("userPassword"));
        colUserRole.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("userRole"));
        colUserMobile.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("userMobile"));
        colUserEmail.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("userEmail"));

        loadUserTable();
        System.out.println("User FXML is loaded!");
    }

    @FXML
    public void handleSaveUser() {
        try {
            if (userIdField.getText().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "User ID is required!").show();
                return;
            }
            UserDTO dto = new UserDTO(
                Integer.parseInt(userIdField.getText()),
                userNameField.getText(),
                userMobileField.getText(),
                userEmailField.getText(),
                userRoleField.getText(),
                userPasswordField.getText()
            );
            boolean saved = userBO.saveUser(dto);
            if (saved) {
                new Alert(Alert.AlertType.INFORMATION, "User Saved!").show();
                clearFields();
                loadUserTable();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Save Failed!").show();
        }
    }

    @FXML
    public void handleSearchUser() {
        try {
            if (userIdField.getText().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "User ID is required to search!").show();
                return;
            }
            UserDTO dto = userBO.searchUser(Integer.parseInt(userIdField.getText()));
            if (dto != null) {
                userNameField.setText(dto.getUserName());
                userPasswordField.setText(dto.getUserPassword());
                userRoleField.setText(dto.getUserRole());
                userMobileField.setText(dto.getUserMobile());
                userEmailField.setText(dto.getUserEmail());
            } else {
                new Alert(Alert.AlertType.ERROR, "User Not Found!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Search Failed!").show();
        }
    }

    @FXML
    public void handleUpdateUser() {
        try {
            if (userIdField.getText().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "User ID is required to update!").show();
                return;
            }
            UserDTO dto = new UserDTO(
                Integer.parseInt(userIdField.getText()),
                userNameField.getText(),
                userMobileField.getText(),
                userEmailField.getText(),
                userRoleField.getText(),
                userPasswordField.getText()
            );
            boolean updated = userBO.updateUser(dto);
            if (updated) {
                new Alert(Alert.AlertType.INFORMATION, "User Updated!").show();
                clearFields();
                loadUserTable();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Update Failed!").show();
        }
    }

    @FXML
    public void handleDeleteUser() {
        try {
            if (userIdField.getText().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "User ID is required to delete!").show();
                return;
            }
            boolean deleted = userBO.deleteUser(Integer.parseInt(userIdField.getText()));
            if (deleted) {
                new Alert(Alert.AlertType.INFORMATION, "User Deleted!").show();
                clearFields();
                loadUserTable();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Delete Failed!").show();
        }
    }

    @FXML
    public void handleResetUser() {
        clearFields();
    }

    private void clearFields() {
        userIdField.clear();
        userNameField.clear();
        userPasswordField.clear();
        userRoleField.clear();
        userMobileField.clear();
        userEmailField.clear();
    }

    private void loadUserTable() {
        try {
            List<UserDTO> list = userBO.getAllUsers();
            tblUser.setItems(FXCollections.observableArrayList(list));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
