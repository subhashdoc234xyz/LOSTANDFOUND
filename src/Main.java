// Main.java - the program starts here.
public class Main {
    public static void main(String[] args) {
        // Make sure the data folder and files exist
        FileHandler.createFilesIfMissing();

        // Show the main menu
        MainMenu.show();
    }
}
