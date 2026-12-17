// DbConnectionTest.java - small program to test the MySQL connection.
// Run it first to check your MySQL settings are correct.
import java.sql.SQLException;

public class DbConnectionTest {
    public static void main(String[] args) {
        System.out.println("Connecting to MySQL as user '" + Constants.DB_USER + "' ...");
        try {
            DatabaseHandler.setup();
            int count = DatabaseHandler.readFoundItems().size();
            System.out.println("SUCCESS: connected to database '" + Constants.DB_NAME + "'.");
            System.out.println("Tables found_items and lost_items are ready.");
            System.out.println("Found items saved so far: " + count);
        } catch (SQLException e) {
            System.out.println("FAILED: " + e.getMessage());
            System.out.println("Check: is MySQL running? Are the user and password correct?");
        }
    }
}
