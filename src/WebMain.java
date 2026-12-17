// WebMain.java - starts the web version (HTML page + MySQL).
import java.io.IOException;
import java.sql.SQLException;

public class WebMain {
    public static void main(String[] args) {
        // Step 1: connect to MySQL and create the database/tables
        try {
            DatabaseHandler.setup();
            System.out.println("MySQL connected. Database '" + Constants.DB_NAME + "' is ready.");
        } catch (SQLException e) {
            System.out.println("WARNING: MySQL is not connected: " + e.getMessage());
            System.out.println("The page will still open, but it will show an error until MySQL works.");
        }

        // Step 2: start the web server
        try {
            WebServer.start();
            System.out.println("Open this address in your browser:  http://localhost:" + Constants.WEB_PORT);
            System.out.println("Press Ctrl+C to stop.");
        } catch (IOException e) {
            System.out.println("Could not start the web server: " + e.getMessage());
            System.out.println("Maybe port " + Constants.WEB_PORT + " is already in use.");
        }
    }
}
