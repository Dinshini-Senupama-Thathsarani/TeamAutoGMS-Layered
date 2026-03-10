package lk.ijse.teamautogms.layered.controller;

import BO.BOFactory;
import BO.custom.PaymentBO;
import dto.PaymentDTO;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.sql.Date;
import java.util.List;
import java.util.ResourceBundle;

public class PaymentController implements Initializable {

    @FXML private TextField txtPaymentId, txtInvoiceId, txtAmount, txtPaymentMethod;
    @FXML private DatePicker pickerPaymentDate;
    @FXML private TableView<PaymentDTO> tblPayment;
    @FXML private TableColumn<PaymentDTO, Integer> colPaymentId, colInvoiceId;
    @FXML private TableColumn<PaymentDTO, Date> colDate;
    @FXML private TableColumn<PaymentDTO, String> colMethod, colStatus;
    @FXML private TableColumn<PaymentDTO, Double> colAmount;

    // ← Replaced: new PaymentModel()  with  BOFactory
    private final PaymentBO paymentBO =
            (PaymentBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.PAYMENT);

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colPaymentId.setCellValueFactory(new PropertyValueFactory<>("paymentId"));
        colInvoiceId.setCellValueFactory(new PropertyValueFactory<>("invoiceId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("paymentDate"));
        colMethod.setCellValueFactory(new PropertyValueFactory<>("paymentMethod"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        loadTable();
    }

    @FXML
    void handleSave(ActionEvent event) {
        try {
            PaymentDTO dto = new PaymentDTO(
                Integer.parseInt(txtPaymentId.getText()),
                Integer.parseInt(txtInvoiceId.getText()),
                Date.valueOf(pickerPaymentDate.getValue()),
                txtPaymentMethod.getText(),
                Double.parseDouble(txtAmount.getText()),
                "Paid");
            if (paymentBO.savePayment(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Payment Successful!").show();
                loadTable(); handleReset(null);
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Save Failed: " + e.getMessage()).show();
        }
    }

    @FXML
    void handleSearch(ActionEvent event) {
        try {
            PaymentDTO dto = paymentBO.searchPayment(Integer.parseInt(txtPaymentId.getText()));
            if (dto != null) {
                txtInvoiceId.setText(String.valueOf(dto.getInvoiceId()));
                pickerPaymentDate.setValue(dto.getPaymentDate().toLocalDate());
                txtAmount.setText(String.valueOf(dto.getAmount()));
                txtPaymentMethod.setText(dto.getPaymentMethod());
            } else {
                new Alert(Alert.AlertType.WARNING, "Payment Record Not Found!").show();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Search Error!").show();
        }
    }

    @FXML
    void handleUpdate(ActionEvent event) {
        try {
            PaymentDTO dto = new PaymentDTO(
                Integer.parseInt(txtPaymentId.getText()),
                Integer.parseInt(txtInvoiceId.getText()),
                Date.valueOf(pickerPaymentDate.getValue()),
                txtPaymentMethod.getText(),
                Double.parseDouble(txtAmount.getText()),
                "Paid");
            if (paymentBO.updatePayment(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Payment Updated!").show();
                loadTable(); handleReset(null);
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Update Failed: " + e.getMessage()).show();
        }
    }

    @FXML
    void handleDelete(ActionEvent event) {
        try {
            if (paymentBO.deletePayment(Integer.parseInt(txtPaymentId.getText()))) {
                new Alert(Alert.AlertType.INFORMATION, "Payment Deleted!").show();
                loadTable(); handleReset(null);
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Delete Failed: " + e.getMessage()).show();
        }
    }

    @FXML
    void handleReset(ActionEvent event) {
        txtPaymentId.clear(); txtInvoiceId.clear();
        txtAmount.clear(); txtPaymentMethod.clear();
        pickerPaymentDate.setValue(null);
    }

    private void loadTable() {
        try {
            List<PaymentDTO> list = paymentBO.getAllPayments();
            tblPayment.setItems(FXCollections.observableArrayList(list));
        } catch (Exception e) { e.printStackTrace(); }
    }
}
