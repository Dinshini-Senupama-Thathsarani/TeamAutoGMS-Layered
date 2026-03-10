package lk.ijse.teamautogms.layered.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import lk.ijse.teamautogms.db.DBConnection;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {

    @FXML private Label totalCustomersLabel;
    @FXML private Label totalVehiclesLabel;
    @FXML private Label pendingServicesLabel;
    @FXML private Label completedServicesLabel;
    @FXML private Label duePaymentsLabel;
    @FXML private Label lowStockLabel;

    
    @FXML
    private BarChart<String, Number> serviceBarChart;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        System.out.println("Dashboard FXML Loaded!");
        loadData();
        loadServiceBarChart();  
    }

    private void loadData() {

        totalCustomersLabel.setText(String.valueOf(
                getCount("SELECT COUNT(*) FROM Customer")
        ));

        totalVehiclesLabel.setText(String.valueOf(
                getCount("SELECT COUNT(*) FROM Vehicle")
        ));

        pendingServicesLabel.setText(String.valueOf(
                getCount("SELECT COUNT(*) FROM Service WHERE service_status = 'Pending'")
        ));

        completedServicesLabel.setText(String.valueOf(
                getCount("SELECT COUNT(*) FROM Service WHERE service_status = 'Completed'")
        ));

        duePaymentsLabel.setText(String.valueOf(
                getCount("SELECT COUNT(*) FROM Payment WHERE payment_status = 'Due'")
        ));

        int lowStockCount = getCount(
                "SELECT COUNT(*) FROM Item WHERE item_quantity < 5"
        );
        lowStockLabel.setText(String.valueOf(lowStockCount));

        if (lowStockCount > 0) {
            lowStockLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
        } else {
            lowStockLabel.setStyle("-fx-text-fill: green;");
        }
    }

   
    private void loadServiceBarChart() {

    serviceBarChart.getData().clear();

    int total = getCount("SELECT COUNT(*) FROM Service");

    int completed = getCount(
            "SELECT COUNT(*) FROM Service WHERE service_status = 'Completed'"
    );

    int pending = getCount(
            "SELECT COUNT(*) FROM Service WHERE service_status = 'Pending'"
    );

    XYChart.Series<String, Number> series = new XYChart.Series<>();
    series.setName("Service Summary");

    series.getData().add(new XYChart.Data<>("Completed", completed));
    series.getData().add(new XYChart.Data<>("Pending", pending));
    series.getData().add(new XYChart.Data<>("Total", total));

    serviceBarChart.getData().add(series);
}

    private int getCount(String query) {
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(query);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Dashboard SQL Error: " + e.getMessage());
        }
        return 0;
    }
}
