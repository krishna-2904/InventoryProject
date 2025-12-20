import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Handles connection to the SQLite database
public class DBConnection {
    private static final String URL = "jdbc:sqlite:inventory.db";

    // Returns a Connection object to the database
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
