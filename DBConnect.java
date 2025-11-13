package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {

    // Edit USER and PASS to match your MySQL credentials
    private static final String URL = "jdbc:mysql://localhost:3306/freelance_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "031006";

    public static Connection getConnection() {
        try {
            // try modern class name, fallback if needed
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
            } catch (ClassNotFoundException ex) {
                Class.forName("com.mysql.jdbc.Driver");
            }
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
