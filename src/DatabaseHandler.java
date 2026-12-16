// DatabaseHandler.java - connects to MySQL and saves/reads items.
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class DatabaseHandler {

    // Make sure the MySQL driver (the jar file in the lib folder) is available
    private static void checkDriver() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL driver not found. Put mysql-connector-j jar file in the lib folder.");
        }
    }

    // Open a connection to the LostFound database
    public static Connection getConnection() throws SQLException {
        checkDriver();
        return DriverManager.getConnection(Constants.DB_URL, Constants.DB_USER, Constants.DB_PASSWORD);
    }

    // Create the database and tables if they do not exist yet
    public static void setup() throws SQLException {
        checkDriver();

        // Step 1: connect to the MySQL server and create the database
        Connection server = DriverManager.getConnection(
                Constants.DB_SERVER_URL, Constants.DB_USER, Constants.DB_PASSWORD);
        Statement st1 = server.createStatement();
        st1.executeUpdate("CREATE DATABASE IF NOT EXISTS " + Constants.DB_NAME);
        st1.close();
        server.close();

        // Step 2: connect to the database and create the two tables
        Connection con = getConnection();
        Statement st2 = con.createStatement();
        st2.executeUpdate("CREATE TABLE IF NOT EXISTS found_items ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "finder_name VARCHAR(100) NOT NULL, "
                + "phone VARCHAR(10) NOT NULL, "
                + "email VARCHAR(100) NOT NULL, "
                + "item_name VARCHAR(100) NOT NULL, "
                + "colour VARCHAR(100) NOT NULL, "
                + "location VARCHAR(200) NOT NULL, "
                + "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
        st2.executeUpdate("CREATE TABLE IF NOT EXISTS lost_items ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "item_name VARCHAR(100) NOT NULL, "
                + "colour VARCHAR(100) NOT NULL, "
                + "result VARCHAR(20) NOT NULL, "
                + "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
        st2.close();
        con.close();
    }

    // Save one found item (the ? marks are filled safely, so no SQL injection)
    public static void saveFoundItem(FoundItem item) throws SQLException {
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO found_items (finder_name, phone, email, item_name, colour, location) "
                + "VALUES (?, ?, ?, ?, ?, ?)");
        ps.setString(1, item.getFinder().getName());
        ps.setString(2, item.getFinder().getPhone());
        ps.setString(3, item.getFinder().getEmail());
        ps.setString(4, item.getItemName());
        ps.setString(5, item.getColour());
        ps.setString(6, item.getLocation());
        ps.executeUpdate();
        ps.close();
        con.close();
    }

    // Read all found items (oldest first)
    public static ArrayList<FoundItem> readFoundItems() throws SQLException {
        ArrayList<FoundItem> list = new ArrayList<FoundItem>();
        Connection con = getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(
                "SELECT finder_name, phone, email, item_name, colour, location "
                + "FROM found_items ORDER BY id");
        while (rs.next()) {
            Person finder = new Person(rs.getString("finder_name"),
                    rs.getString("phone"), rs.getString("email"));
            list.add(new FoundItem(rs.getString("item_name"), rs.getString("colour"),
                    finder, rs.getString("location")));
        }
        rs.close();
        st.close();
        con.close();
        return list;
    }

    // Save one lost request (result is FOUND, POSSIBLE or NOT FOUND)
    public static void saveLostRequest(String itemName, String colour, String result) throws SQLException {
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO lost_items (item_name, colour, result) VALUES (?, ?, ?)");
        ps.setString(1, itemName);
        ps.setString(2, colour);
        ps.setString(3, result);
        ps.executeUpdate();
        ps.close();
        con.close();
    }
}
