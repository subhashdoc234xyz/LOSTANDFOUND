// Constants.java - file paths and fixed messages used in the program.
public class Constants {
    // Folder and file paths
    public static final String DATA_FOLDER = "data";
    public static final String FOUND_FILE = "data/found_items.txt";
    public static final String LOST_FILE = "data/lost_items.txt";

    // Separator used between values in the text files
    public static final String SEPARATOR = "|";

    // MySQL database settings (change these if your MySQL is different)
    public static final String DB_NAME = "LostFound";
    public static final String DB_USER = "root";
    public static final String DB_PASSWORD = "subhashz";
    public static final String DB_OPTIONS = "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    public static final String DB_SERVER_URL = "jdbc:mysql://localhost:3306/" + DB_OPTIONS;
    public static final String DB_URL = "jdbc:mysql://localhost:3306/" + DB_NAME + DB_OPTIONS;

    // Admin password (only the admin can view all found items)
    public static final String ADMIN_PASSWORD = "LostFound@admin";

    // Web page settings
    public static final int WEB_PORT = 8080;
    public static final String WEB_FOLDER = "web";

    // Fixed messages
    public static final String MSG_INVALID_CHOICE = "Invalid choice. Please enter a number from 1 to 4.";
    public static final String MSG_GOODBYE = "Thank you for using Lost And Found. Goodbye!";
    public static final String MSG_SAVED = "Success! The found item has been saved. Thank you for helping!";
    public static final String MSG_FOUND = "Good news! Your item has been found.";
    public static final String MSG_POSSIBLE = "Possible match: an item with the same name was found, but the colour is different.";
    public static final String MSG_NOT_FOUND = "Sorry, your item has not been found yet.";
    public static final String MSG_WRONG_PASSWORD = "Wrong admin password. Access denied.";
    public static final String MSG_NO_ITEMS = "No found items have been saved yet.";
    public static final String MSG_BAD_PHONE = "Invalid phone number. It must have exactly 10 digits.";
    public static final String MSG_BAD_EMAIL = "Invalid email. It must contain @ and . (example: name@mail.com)";
    public static final String MSG_EMPTY = "This field cannot be empty. Please try again.";
    public static final String MSG_BAD_NUMBER = "Please enter a number, not letters.";
}
