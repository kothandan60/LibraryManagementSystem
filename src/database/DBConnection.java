package database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Database URL
    private static final String URL = "jdbc:mysql://localhost:3306/library_db";

    // MySQL Username
    private static final String USER = "root";

    // MySQL Password
    private static final String PASSWORD = "Giri@2006";

    // Method to establish connection
    public static Connection getConnection() {

        Connection con = null;

        try {

            con = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Connected Successfully!");

        } catch (SQLException e) {

            System.out.println("Connection Failed!");
            e.printStackTrace();

        }

        return con;
    }
}