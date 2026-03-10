package lk.ijse.teamautogms.layered.controller;

import BO.BOFactory;
import BO.custom.VehicleBO;
import dto.VehicleDTO;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class VehicleController implements Initializable {

    @FXML
    private TextField carIdField, carNumField, carModelField, carCompanyField, manufacturedYearField, customerIdField;

    @FXML
    private TableView<VehicleDTO> tblVehicle;

    @FXML
    private TableColumn<VehicleDTO, Integer> colCarId, colCustomerId;

    @FXML
    private TableColumn<VehicleDTO, String> colCarNum, colCarModel, colCarCompany, colManufacturedYear;

    // ← Replaced: new VehicleModel()  with  BOFactory
    private final VehicleBO vehicleBO =
            (VehicleBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.VEHICLE);

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colCarId.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("carId"));
        colCustomerId.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("customerId"));
        colCarNum.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("carNum"));
        colCarModel.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("carModel"));
        colCarCompany.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("carCompany"));
        colManufacturedYear.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("manufacturedYear"));

        loadVehicleTable();
        System.out.println("Vehicle FXML is loaded!");
    }

    @FXML
    public void handleSaveVehicle() {
        try {
            if (customerIdField.getText().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Customer ID is required!").show();
                return;
            }
            VehicleDTO dto = new VehicleDTO(
                carNumField.getText(),
                carModelField.getText(),
                carCompanyField.getText(),
                manufacturedYearField.getText(),
                Integer.parseInt(customerIdField.getText())
            );
            boolean saved = vehicleBO.saveVehicle(dto);
            if (saved) {
                new Alert(Alert.AlertType.INFORMATION, "Vehicle Saved!").show();
                clearFields();
                loadVehicleTable();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Save Failed!").show();
        }
    }

    @FXML
    public void handleSearchVehicle(ActionEvent event) {
        try {
            if (carIdField.getText().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Car ID is required to search!").show();
                return;
            }
            VehicleDTO dto = vehicleBO.searchVehicle(carIdField.getText());
            if (dto != null) {
                carNumField.setText(dto.getCarNum());
                carModelField.setText(dto.getCarModel());
                carCompanyField.setText(dto.getCarCompany());
                manufacturedYearField.setText(dto.getManufacturedYear());
                customerIdField.setText(String.valueOf(dto.getCustomerId()));
            } else {
                new Alert(Alert.AlertType.ERROR, "Vehicle Not Found!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Search Failed!").show();
        }
    }

    @FXML
    public void handleVehicleUpdate() {
        try {
            if (carIdField.getText().isEmpty() || customerIdField.getText().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Car ID and Customer ID are required!").show();
                return;
            }
            VehicleDTO dto = new VehicleDTO(
                Integer.parseInt(carIdField.getText()),
                carNumField.getText(),
                carModelField.getText(),
                carCompanyField.getText(),
                manufacturedYearField.getText(),
                Integer.parseInt(customerIdField.getText())
            );
            boolean updated = vehicleBO.updateVehicle(dto);
            if (updated) {
                new Alert(Alert.AlertType.INFORMATION, "Vehicle Updated!").show();
                clearFields();
                loadVehicleTable();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Update Failed!").show();
        }
    }

    @FXML
    public void handleVehicleDelete() {
        try {
            if (carIdField.getText().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Car ID is required to delete!").show();
                return;
            }
            boolean deleted = vehicleBO.deleteVehicle(carIdField.getText());
            if (deleted) {
                new Alert(Alert.AlertType.INFORMATION, "Vehicle Deleted!").show();
                clearFields();
                loadVehicleTable();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Delete Failed!").show();
        }
    }

    @FXML
    public void handleReset() {
        clearFields();
    }

    private void clearFields() {
        carIdField.clear();
        carNumField.clear();
        carModelField.clear();
        carCompanyField.clear();
        manufacturedYearField.clear();
        customerIdField.clear();
    }

    private void loadVehicleTable() {
        try {
            List<VehicleDTO> list = vehicleBO.getAllVehicles();
            tblVehicle.setItems(FXCollections.observableArrayList(list));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
