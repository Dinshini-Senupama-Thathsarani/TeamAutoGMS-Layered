package lk.ijse.teamautogms.layered.controller;

import BO.BOFactory;
import BO.custom.ItemBO;
import dto.ItemDTO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ItemController implements Initializable {

    @FXML private TextField itemIdField, itemNameField, itemColorField, itemModelField,
                            itemYearField, itemQuantityField, itemPriceField;
    @FXML private ComboBox<Integer> categoryComboBox;
    @FXML private TableView<ItemDTO> tblItem;
    @FXML private TableColumn<ItemDTO, Integer> colItemId, colItemYear, colItemQuantity, colCategoryID;
    @FXML private TableColumn<ItemDTO, String> colItemName, colItemColor, colItemModel;
    @FXML private TableColumn<ItemDTO, Double> colItemPrice;

    // ← Replaced: new ItemModel()  with  BOFactory
    private final ItemBO itemBO =
            (ItemBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.ITEM);

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colItemId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        colItemName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        colItemColor.setCellValueFactory(new PropertyValueFactory<>("itemColor"));
        colItemModel.setCellValueFactory(new PropertyValueFactory<>("itemModel"));
        colItemYear.setCellValueFactory(new PropertyValueFactory<>("itemYear"));
        colItemQuantity.setCellValueFactory(new PropertyValueFactory<>("itemQuantity"));
        colItemPrice.setCellValueFactory(new PropertyValueFactory<>("itemPrice"));
        colCategoryID.setCellValueFactory(new PropertyValueFactory<>("categoryId"));

        loadItemTable();
        loadCategoryIds();

        tblItem.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) fillFields(newVal);
        });
    }

    private void loadCategoryIds() {
        try {
            categoryComboBox.setItems(FXCollections.observableArrayList(itemBO.getAllCategoryIds()));
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void fillFields(ItemDTO dto) {
        itemIdField.setText(String.valueOf(dto.getItemId()));
        itemNameField.setText(dto.getItemName());
        itemColorField.setText(dto.getItemColor());
        itemModelField.setText(dto.getItemModel());
        itemYearField.setText(String.valueOf(dto.getItemYear()));
        itemQuantityField.setText(String.valueOf(dto.getItemQuantity()));
        itemPriceField.setText(String.valueOf(dto.getItemPrice()));
        categoryComboBox.setValue(dto.getCategoryId());
    }

    @FXML
    public void handleSaveItem() {
        try {
            if (categoryComboBox.getValue() == null) {
                new Alert(Alert.AlertType.WARNING, "Category ID is required!").show();
                return;
            }
            int qty = Integer.parseInt(itemQuantityField.getText());
            ItemDTO dto = new ItemDTO(itemNameField.getText(), itemModelField.getText(),
                itemColorField.getText(), Integer.parseInt(itemYearField.getText()),
                qty, Double.parseDouble(itemPriceField.getText()), categoryComboBox.getValue());

            if (itemBO.saveItem(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Item Saved Successfully!").show();
                if (qty < 5) new Alert(Alert.AlertType.WARNING, "⚠ Low Stock Alert!\nItem quantity is less than 5.").show();
                loadItemTable(); handleReset();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Save Failed: " + e.getMessage()).show();
        }
    }

    @FXML
    public void handleUpdateItem() {
        try {
            int qty = Integer.parseInt(itemQuantityField.getText());
            ItemDTO dto = new ItemDTO(Integer.parseInt(itemIdField.getText()),
                itemNameField.getText(), itemModelField.getText(), itemColorField.getText(),
                Integer.parseInt(itemYearField.getText()), qty,
                Double.parseDouble(itemPriceField.getText()), categoryComboBox.getValue());

            if (itemBO.updateItem(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Item Updated!").show();
                if (qty < 5) new Alert(Alert.AlertType.WARNING, "⚠ Low Stock Alert!\nItem quantity is less than 5.").show();
                loadItemTable(); handleReset();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Update Failed!").show();
        }
    }

    @FXML
    public void handleSearchItem() {
        try {
            ItemDTO dto = itemBO.searchItem(itemIdField.getText());
            if (dto != null) fillFields(dto);
            else new Alert(Alert.AlertType.WARNING, "Item Not Found!").show();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    public void handleDeleteItem() {
        try {
            if (itemBO.deleteItem(itemIdField.getText())) {
                new Alert(Alert.AlertType.INFORMATION, "Item Deleted!").show();
                loadItemTable(); handleReset();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    public void handleReset() {
        itemIdField.clear(); itemNameField.clear(); itemColorField.clear();
        itemModelField.clear(); itemYearField.clear(); itemQuantityField.clear();
        itemPriceField.clear(); categoryComboBox.getSelectionModel().clearSelection();
    }

    private void loadItemTable() {
        try {
            tblItem.setItems(FXCollections.observableArrayList(itemBO.getAllItems()));
        } catch (Exception e) { e.printStackTrace(); }
    }
}
