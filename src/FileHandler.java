// FileHandler.java - reads and writes the text files.
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class FileHandler {

    // Create the data folder and both files if they do not exist
    public static void createFilesIfMissing() {
        try {
            File folder = new File(Constants.DATA_FOLDER);
            if (!folder.exists()) {
                folder.mkdirs();
            }
            File found = new File(Constants.FOUND_FILE);
            if (!found.exists()) {
                found.createNewFile();
            }
            File lost = new File(Constants.LOST_FILE);
            if (!lost.exists()) {
                lost.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Warning: could not create data files: " + e.getMessage());
        }
    }

    // Add one line at the end of a file
    private static void appendLine(String path, String line) {
        try {
            FileWriter fw = new FileWriter(path, true); // true = keep old data
            PrintWriter pw = new PrintWriter(fw);
            pw.println(line);
            pw.close();
        } catch (IOException e) {
            System.out.println("Error: could not save to file: " + e.getMessage());
        }
    }

    // Save a found item
    public static void saveFoundItem(FoundItem item) {
        createFilesIfMissing();
        appendLine(Constants.FOUND_FILE, item.toFileLine());
    }

    // Save a lost request
    public static void saveLostItem(LostItem item) {
        createFilesIfMissing();
        appendLine(Constants.LOST_FILE, item.toFileLine());
    }

    // Read all found items from the file
    public static ArrayList<FoundItem> readFoundItems() {
        createFilesIfMissing();
        ArrayList<FoundItem> list = new ArrayList<FoundItem>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(Constants.FOUND_FILE));
            String line = br.readLine();
            while (line != null) {
                if (!line.trim().isEmpty()) {
                    FoundItem item = FoundItem.fromFileLine(line);
                    if (item != null) {
                        list.add(item);
                    }
                }
                line = br.readLine();
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error: could not read file: " + e.getMessage());
        }
        return list;
    }
}
