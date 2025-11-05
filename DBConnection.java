package DHR;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // ✅ Added allowPublicKeyRetrieval=true to fix authentication error
    private static final String URL =
            "jdbc:mysql://localhost:3306/digital_health?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    private static final String USER = "root";          // your MySQL username
    private static final String PASSWORD = "LMN@";      // your MySQL password

    public static Connection getConnection() throws SQLException {
        // JDBC 4+ automatically loads the driver
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}