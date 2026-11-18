package connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DB {

    private static DB instance;
    private Connection connection;

    private DB() {
        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL Driver Loaded Successfully");

            // Build connection
            String url = "jdbc:mysql://localhost:3306/airport?useSSL=false&serverTimezone=UTC";
            String username = "root";
            String password = "1234";

            connection = DriverManager.getConnection(url, username, password);

            System.out.println("DATABASE CONNECTED SUCCESSFULLY!");

        } catch (Exception e) {
            System.out.println("❌ DATABASE CONNECTION FAILED");
            e.printStackTrace(); // ← MUST HAVE THIS
        }
    }

    public static synchronized Connection getConnection() {
        if (instance == null) {
            instance = new DB();
        }
        return instance.connection;
    }
}
