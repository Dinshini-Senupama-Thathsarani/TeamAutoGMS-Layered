package lk.ijse.teamautogms.layered.controller;

import BO.BOFactory;
import BO.custom.ServiceBO;
import dto.ServiceDTO;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class ServiceController implements Initializable {

    @FXML private TextField serviceIdField, userIdField, carIdField, itemIdField;
    @FXML private TextArea serviceDescriptionArea;
    @FXML private DatePicker startDatePicker, endDatePicker, estimatedCompletionPicker;
    @FXML private RadioButton rbCompleted, rbPending;
    @FXML private CheckBox cbOilChange, cbBrakeService, cbEngineRepair, cbElectrical, cbACService, cbPaint, cbSpareParts;
    @FXML private TableView<ServiceDTO> tblService;
    @FXML private TableColumn<ServiceDTO, Integer> colServiceId, colUserId, colCarId, colItemId;
    @FXML private TableColumn<ServiceDTO, String> colServiceType, colServiceStatus;
    @FXML private TableColumn<ServiceDTO, LocalDate> colStartDate, colEndDate, colEstimated;

    private final ServiceBO serviceBO =
            (ServiceBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.SERVICE);
    private final ToggleGroup statusGroup = new ToggleGroup();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        rbCompleted.setToggleGroup(statusGroup);
        rbPending.setToggleGroup(statusGroup);
        colServiceId.setCellValueFactory(new PropertyValueFactory<>("serviceId"));
        colServiceType.setCellValueFactory(new PropertyValueFactory<>("serviceType"));
        colServiceStatus.setCellValueFactory(new PropertyValueFactory<>("serviceStatus"));
        colUserId.setCellValueFactory(new PropertyValueFactory<>("userId"));
        colCarId.setCellValueFactory(new PropertyValueFactory<>("carId"));
        colItemId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        colStartDate.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        colEndDate.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        colEstimated.setCellValueFactory(new PropertyValueFactory<>("estimatedCompletion"));
        loadServiceTable();
    }

    @FXML
    public void handleSave() {
        if (carIdField.getText().isEmpty() || userIdField.getText().isEmpty() || itemIdField.getText().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill in all ID fields!").show();
            return;
        }
        try {
            boolean isSuccess = serviceBO.saveServiceWithTransaction(createDTOFromFields(), 1);
            if (isSuccess) {
                new Alert(Alert.AlertType.INFORMATION, "Service Saved & Item Stock Updated!").show();
                loadServiceTable(); handleReset();
            } else {
                new Alert(Alert.AlertType.ERROR, "Transaction Failed! Stock was not updated.").show();
            }
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Input Error: IDs must be numbers.").show();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
        }
    }

    @FXML
    public void handleUpdate() {
        try {
            ServiceDTO dto = createDTOFromFields();
            dto.setServiceId(Integer.parseInt(serviceIdField.getText()));
            if (serviceBO.updateService(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Service Updated!").show();
                loadServiceTable();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Update Error: " + e.getMessage()).show();
        }
    }

    @FXML
    public void handleSearch() {
        try {
            ServiceDTO dto = serviceBO.searchService(serviceIdField.getText());
            if (dto != null) {
                userIdField.setText(String.valueOf(dto.getUserId()));
                carIdField.setText(String.valueOf(dto.getCarId()));
                itemIdField.setText(String.valueOf(dto.getItemId()));
                if (serviceDescriptionArea != null) serviceDescriptionArea.setText(dto.getServiceDesc());
                startDatePicker.setValue(dto.getStartDate());
                endDatePicker.setValue(dto.getEndDate());
                estimatedCompletionPicker.setValue(dto.getEstimatedCompletion());
                if ("Completed".equalsIgnoreCase(dto.getServiceStatus())) rbCompleted.setSelected(true);
                else rbPending.setSelected(true);
                String types = dto.getServiceType();
                cbOilChange.setSelected(types.contains("Oil Change"));
                cbBrakeService.setSelected(types.contains("Brake Service"));
                cbEngineRepair.setSelected(types.contains("Engine Repair"));
                cbElectrical.setSelected(types.contains("Electrical Diagnosis"));
                cbACService.setSelected(types.contains("AC Service"));
                cbPaint.setSelected(types.contains("Dent and Paint"));
                cbSpareParts.setSelected(types.contains("Spareparts Replacement"));
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    public void handleReset() {
        serviceIdField.clear(); userIdField.clear(); carIdField.clear(); itemIdField.clear();
        if (serviceDescriptionArea != null) serviceDescriptionArea.clear();
        startDatePicker.setValue(null); endDatePicker.setValue(null); estimatedCompletionPicker.setValue(null);
        cbOilChange.setSelected(false); cbBrakeService.setSelected(false); cbEngineRepair.setSelected(false);
        cbElectrical.setSelected(false); cbACService.setSelected(false); cbPaint.setSelected(false);
        cbSpareParts.setSelected(false); rbPending.setSelected(true);
    }

    @FXML
    public void handleDelete() {
        try {
            if (serviceBO.deleteService(serviceIdField.getText())) {
                new Alert(Alert.AlertType.INFORMATION, "Service Deleted!").show();
                loadServiceTable(); handleReset();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    public void handlePrint(ActionEvent event) {
        try {
            serviceBO.printServiceReport();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Report Error: " + e.getMessage()).show();
        }
    }

    private ServiceDTO createDTOFromFields() {
        return new ServiceDTO(getSelectedServiceTypes(), serviceDescriptionArea.getText(),
            rbCompleted.isSelected() ? "Completed" : "Pending",
            Integer.parseInt(carIdField.getText()), Integer.parseInt(userIdField.getText()),
            startDatePicker.getValue(), endDatePicker.getValue(),
            estimatedCompletionPicker.getValue(), Integer.parseInt(itemIdField.getText()));
    }

    private String getSelectedServiceTypes() {
        StringBuilder types = new StringBuilder();
        if (cbOilChange.isSelected())    types.append("Oil Change, ");
        if (cbBrakeService.isSelected()) types.append("Brake Service, ");
        if (cbEngineRepair.isSelected()) types.append("Engine Repair, ");
        if (cbElectrical.isSelected())   types.append("Electrical, ");
        if (cbACService.isSelected())    types.append("AC Service, ");
        if (cbPaint.isSelected())        types.append("Paint, ");
        if (cbSpareParts.isSelected())   types.append("Spare Parts, ");
        String result = types.toString();
        return result.isEmpty() ? "General Checkup" : result.replaceAll(", $", "");
    }

    private void loadServiceTable() {
        try {
            List<ServiceDTO> list = serviceBO.getAllServices();
            tblService.setItems(FXCollections.observableArrayList(list));
        } catch (Exception e) { e.printStackTrace(); }
    }
}
