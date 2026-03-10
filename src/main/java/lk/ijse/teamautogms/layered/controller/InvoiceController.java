package lk.ijse.teamautogms.layered.controller;

import BO.BOFactory;
import BO.custom.InvoiceBO;
import dto.InvoiceDTO;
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

public class InvoiceController implements Initializable {

    @FXML private TextField txtInvoiceId, txtServiceId, txtItemId;
    @FXML private DatePicker txtInvoiceDate;
    @FXML private TableView<InvoiceDTO> tblInvoice;
    @FXML private TableColumn<InvoiceDTO, Integer> colInvoiceId, colServiceId, colItemId;
    @FXML private TableColumn<InvoiceDTO, Date> colInvoiceDate;

    // ← Replaced: new InvoiceModel()  with  BOFactory
    private final InvoiceBO invoiceBO =
            (InvoiceBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.INVOICE);

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colInvoiceId.setCellValueFactory(new PropertyValueFactory<>("invoiceId"));
        colServiceId.setCellValueFactory(new PropertyValueFactory<>("serviceId"));
        colInvoiceDate.setCellValueFactory(new PropertyValueFactory<>("invoiceDate"));
        if (colItemId != null) colItemId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        if (txtInvoiceDate != null) txtInvoiceDate.setEditable(false);
        loadTable();
    }

    @FXML
    void handleSave(ActionEvent event) {
        try {
            if (txtInvoiceId.getText().isEmpty() || txtServiceId.getText().isEmpty() || txtItemId.getText().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "All ID fields are required!").show();
                return;
            }
            int invId  = Integer.parseInt(txtInvoiceId.getText());
            int serId  = Integer.parseInt(txtServiceId.getText());
            int itemId = Integer.parseInt(txtItemId.getText());

            if (invoiceBO.isServiceInvoiced(serId)) {
                new Alert(Alert.AlertType.ERROR, "Service ID " + serId + " already has an invoice!").show();
                return;
            }
            if (invoiceBO.saveInvoice(new InvoiceDTO(invId, serId, itemId))) {
                new Alert(Alert.AlertType.INFORMATION, "Invoice Saved!").show();
                loadTable(); handleReset(null);
            }
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Invalid Input: IDs must be numbers!").show();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
        }
    }

    @FXML
    void handleSearch(ActionEvent event) {
        try {
            if (txtInvoiceId.getText().isEmpty()) return;
            InvoiceDTO dto = invoiceBO.searchInvoice(Integer.parseInt(txtInvoiceId.getText()));
            if (dto != null) {
                txtServiceId.setText(String.valueOf(dto.getServiceId()));
                txtItemId.setText(String.valueOf(dto.getItemId()));
                if (txtInvoiceDate != null && dto.getInvoiceDate() != null)
                    txtInvoiceDate.setValue(dto.getInvoiceDate().toLocalDate());
            } else {
                new Alert(Alert.AlertType.WARNING, "Invoice Not Found!").show();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Search Error!").show();
        }
    }

    @FXML
    void handleUpdate(ActionEvent event) {
        try {
            InvoiceDTO dto = new InvoiceDTO(
                Integer.parseInt(txtInvoiceId.getText()),
                Integer.parseInt(txtServiceId.getText()),
                Integer.parseInt(txtItemId.getText()));
            if (invoiceBO.updateInvoice(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Updated successfully!").show();
                loadTable();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Update Failed!").show();
        }
    }

    @FXML
    void handleDelete(ActionEvent event) {
        try {
            if (txtInvoiceId.getText().isEmpty()) return;
            if (invoiceBO.deleteInvoice(Integer.parseInt(txtInvoiceId.getText()))) {
                new Alert(Alert.AlertType.INFORMATION, "Invoice Deleted!").show();
                loadTable(); handleReset(null);
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Delete Failed!").show();
        }
    }

    @FXML
    void handleReset(ActionEvent event) {
        txtInvoiceId.clear(); txtServiceId.clear(); txtItemId.clear();
        if (txtInvoiceDate != null) txtInvoiceDate.setValue(null);
    }

    @FXML
    void handlePrint(ActionEvent event) {
        try { invoiceBO.printInvoiceReport(); }
        catch (Exception e) { e.printStackTrace(); }
    }

    private void loadTable() {
        try {
            List<InvoiceDTO> list = invoiceBO.getAllInvoices();
            tblInvoice.setItems(FXCollections.observableArrayList(list));
        } catch (Exception e) {
            System.err.println("Table Load Error: " + e.getMessage());
        }
    }
}
