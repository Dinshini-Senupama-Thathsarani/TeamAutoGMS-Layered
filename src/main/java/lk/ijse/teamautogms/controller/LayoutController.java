package lk.ijse.teamautogms.layered.controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.AnchorPane;
import lk.ijse.teamautogms.layered.App;  // ← fixed import

public class LayoutController implements Initializable {

    @FXML 
    private AnchorPane mainContent;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("Layout is loaded !");
    }

    @FXML
    private void btnLogoutOnAction(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Logout");
        alert.setHeaderText(null);
        alert.setContentText("Are you sure you want to logout?");

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    App.setRoot("Login");
                    System.out.println("User logged out. Returning to Login page.");
                } catch (IOException e) {
                    e.printStackTrace();
                    new Alert(Alert.AlertType.ERROR, "Could not load Login page!").show();
                }
            }
        });
    }

    @FXML
    private void clickUserNav() throws IOException {
        Parent fxml = App.loadFXML("User");
        mainContent.getChildren().setAll(fxml);
    }

    @FXML
    private void clickCustomerNav() throws IOException {
        Parent fxml = App.loadFXML("Customer");
        mainContent.getChildren().setAll(fxml);
    }

    @FXML
    private void clickVehicleNav() throws IOException {
        Parent fxml = App.loadFXML("Vehicle");
        mainContent.getChildren().setAll(fxml);
    }

    @FXML
    private void clickDashboardNav() throws IOException {
        Parent fxml = App.loadFXML("Dashboard");
        mainContent.getChildren().setAll(fxml);
    }

    @FXML
    private void clickServiceNav() throws IOException {
        Parent fxml = App.loadFXML("Service");
        mainContent.getChildren().setAll(fxml);
    }

    @FXML
    private void clickItemNav() throws IOException {
        Parent fxml = App.loadFXML("Item");
        mainContent.getChildren().setAll(fxml);
    }

    @FXML
    private void clickCategoryNav() throws IOException {
        Parent fxml = App.loadFXML("Category");
        mainContent.getChildren().setAll(fxml);
    }

    @FXML
    private void clickInvoiceNav() throws IOException {
        Parent fxml = App.loadFXML("Invoice");
        mainContent.getChildren().setAll(fxml);
    }

    @FXML
    private void clickPaymentNav() throws IOException {
        Parent fxml = App.loadFXML("Payment");
        mainContent.getChildren().setAll(fxml);
    }
}
