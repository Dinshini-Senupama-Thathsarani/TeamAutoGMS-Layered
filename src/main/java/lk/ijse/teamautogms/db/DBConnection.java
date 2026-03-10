package lk.ijse.teamautogms.db;

import java.sql.Connection;  
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection { 

    private static final String DB_URL = "jdbc:mysql://localhost:3306/gms";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "mysql";                                         

    private static DBConnection instance;
    private Connection connection;

    private DBConnection() throws SQLException {
        connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
        System.out.println("Database Connected!");
    }

    public static DBConnection getInstance() throws SQLException {
        if (instance == null || instance.connection.isClosed()) {
            instance = new DBConnection();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}
 