package lk.ijse.teamautogms.layered.controller;

import BO.BOFactory;
import BO.custom.CategoryBO;
import dto.CategoryDTO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class CategoryController implements Initializable {

    @FXML private TextField categoryIdField, categoryNameField;
    @FXML private TableView<CategoryDTO> tblCategory;
    @FXML private TableColumn<CategoryDTO, Integer> colCategoryId;
    @FXML private TableColumn<CategoryDTO, String> colCategoryName;

    // ← Replaced: new CategoryModel()  with  BOFactory
    private final CategoryBO categoryBO =
            (CategoryBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.CATEGORY);

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colCategoryId.setCellValueFactory(new PropertyValueFactory<>("categoryId"));
        colCategoryName.setCellValueFactory(new PropertyValueFactory<>("categoryName"));
        loadCategoryTable();
    }

    @FXML
    public void handleSave() {
        String name = categoryNameField.getText();
        if (name.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Category name cannot be empty!").show();
            return;
        }
        try {
            if (categoryBO.saveCategory(new CategoryDTO(name))) {
                new Alert(Alert.AlertType.INFORMATION, "Category Saved!").show();
                loadCategoryTable(); handleReset();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }

    @FXML
    public void handleSearch() {
        if (categoryIdField.getText().isEmpty()) return;
        try {
            CategoryDTO dto = categoryBO.searchCategory(categoryIdField.getText());
            if (dto != null) categoryNameField.setText(dto.getCategoryName());
            else new Alert(Alert.AlertType.WARNING, "Category ID not found!").show();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    public void handleUpdate() {
        try {
            CategoryDTO dto = new CategoryDTO(
                Integer.parseInt(categoryIdField.getText()),
                categoryNameField.getText());
            if (categoryBO.updateCategory(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Category Updated!").show();
                loadCategoryTable();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Update Error: Select a category first!").show();
        }
    }

    @FXML
    public void handleDelete() {
        try {
            if (categoryBO.deleteCategory(categoryIdField.getText())) {
                new Alert(Alert.AlertType.INFORMATION, "Category Deleted!").show();
                loadCategoryTable(); handleReset();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    public void handleReset() {
        categoryIdField.clear();
        categoryNameField.clear();
    }

    private void loadCategoryTable() {
        try {
            List<CategoryDTO> list = categoryBO.getAllCategories();
            tblCategory.setItems(FXCollections.observableArrayList(list));
        } catch (Exception e) { e.printStackTrace(); }
    }
}
