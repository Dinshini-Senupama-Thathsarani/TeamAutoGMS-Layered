package lk.ijse.teamautogms.layered.controller;

import BO.BOFactory;
import BO.custom.UserBO;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import lk.ijse.teamautogms.layered.App;  // ← fixed import

public class LoginController implements Initializable {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    // ← Replaced: new UserModel()  with  BOFactory
    private final UserBO userBO =
            (UserBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.USER);

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("Login FXML is loaded!");

        passwordField.setOnAction(event -> {
            try {
                login();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }

    @FXML
    private void login() throws IOException {
        String username = usernameField.getText();
        String password = passwordField.getText();

        try {
            boolean isValidUser = userBO.checkCredentials(username, password);

            if (isValidUser) {
                System.out.println("Login Successful: " + username);
                App.setRoot("Layout");
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Login Failed");
                alert.setHeaderText("Invalid Credentials");
                alert.setContentText("The username or password you entered is incorrect.");
                alert.show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
        }
    }
}
