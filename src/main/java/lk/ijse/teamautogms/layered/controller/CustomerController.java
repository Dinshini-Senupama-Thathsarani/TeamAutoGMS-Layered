package lk.ijse.teamautogms.layered.controller;

import BO.BOFactory;
import BO.custom.CustomerBO;
import dto.CustomerDTO;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class CustomerController implements Initializable {

    @FXML public TextField idField;
    @FXML public TextField nameField;
    @FXML public TextField mobileField;
    @FXML public TextField emailField;
    @FXML public TextArea addressField;

    @FXML public TableView<CustomerDTO> tblCustomer;
    @FXML public TableColumn<CustomerDTO, Integer> colId;
    @FXML public TableColumn<CustomerDTO, String> colName;
    @FXML public TableColumn<CustomerDTO, String> colMobile;
    @FXML public TableColumn<CustomerDTO, String> colEmail;
    @FXML public TableColumn<CustomerDTO, String> colAddress;

    // Get CustomerBO through BOFactory (replaces new CustomerModel())
    private final CustomerBO customerBO =
            (CustomerBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.CUSTOMER);

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("name"));
        colMobile.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("mobile"));
        colEmail.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("email"));
        colAddress.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("address"));
        loadCustomerTable();
    }

    @FXML
    public void handleSaveCustomer() {
        try {
            CustomerDTO dto = new CustomerDTO(
                    nameField.getText(),
                    mobileField.getText(),
                    emailField.getText(),
                    addressField.getText()
            );
            boolean saved = customerBO.saveCustomer(dto);
            if (saved) {
                new Alert(Alert.AlertType.INFORMATION, "Customer Saved!").show();
                clearFields();
                loadCustomerTable();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void handleSearchCustomer(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            try {
                CustomerDTO dto = customerBO.searchCustomer(idField.getText());
                if (dto != null) {
                    nameField.setText(dto.getName());
                    mobileField.setText(dto.getMobile());
                    emailField.setText(dto.getEmail());
                    addressField.setText(dto.getAddress());
                } else {
                    new Alert(Alert.AlertType.ERROR, "Customer Not Found!").show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    public void handleCustomerUpdate() {
        try {
            CustomerDTO dto = new CustomerDTO(
                    Integer.parseInt(idField.getText()),
                    nameField.getText(),
                    mobileField.getText(),
                    emailField.getText(),
                    addressField.getText()
            );
            boolean updated = customerBO.updateCustomer(dto);
            if (updated) {
                new Alert(Alert.AlertType.INFORMATION, "Customer Updated!").show();
                clearFields();
                loadCustomerTable();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void handleCustomerDelete() {
        try {
            boolean deleted = customerBO.deleteCustomer(idField.getText());
            if (deleted) {
                new Alert(Alert.AlertType.INFORMATION, "Customer Deleted!").show();
                clearFields();
                loadCustomerTable();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void handleReset() {
        clearFields();
    }

    @FXML
    public void handlePrint(ActionEvent event) {
        try {
            customerBO.printCustomerReport();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void clearFields() {
        idField.clear();
        nameField.clear();
        mobileField.clear();
        emailField.clear();
        addressField.clear();
    }

    private void loadCustomerTable() {
        try {
            List<CustomerDTO> list = customerBO.getAllCustomers();
            tblCustomer.setItems(FXCollections.observableArrayList(list));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}