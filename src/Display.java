// Display.java - prints menus, headings, tables and messages.
import java.util.ArrayList;

public class Display {

    public static void printHeading(String text) {
        System.out.println();
        System.out.println("==============================================");
        System.out.println("  " + text);
        System.out.println("==============================================");
    }

    public static void printMessage(String text) {
        System.out.println();
        System.out.println(">> " + text);
    }

    public static void printMainMenu() {
        printHeading("LOST AND FOUND");
        System.out.println("1. I found an item (Finder)");
        System.out.println("2. I lost an item (Owner)");
        System.out.println("3. View all found items (Admin)");
        System.out.println("4. Exit");
        System.out.println("----------------------------------------------");
    }

    // Show the finder's contact details so the owner can call or write
    public static void printContact(FoundItem item) {
        System.out.println("  Item     : " + item.getItemName() + " (" + item.getColour() + ")");
        System.out.println("  Found at : " + item.getLocation());
        System.out.println("  Finder   : " + item.getFinder().getName());
        System.out.println("  Phone    : " + item.getFinder().getPhone());
        System.out.println("  Email    : " + item.getFinder().getEmail());
        System.out.println();
    }

    public static void printContactList(ArrayList<FoundItem> list) {
        for (int i = 0; i < list.size(); i++) {
            printContact(list.get(i));
        }
    }

    // Make text the same width by adding spaces at the end
    private static String pad(String text, int width) {
        String result = text;
        while (result.length() < width) {
            result = result + " ";
        }
        return result;
    }

    // Print all found items in a neat table
    public static void printTable(ArrayList<FoundItem> list) {
        String[] titles = {"No", "Item", "Colour", "Location", "Finder", "Phone", "Email"};

        // Start with the title width, then grow to fit the longest value
        int[] w = new int[titles.length];
        for (int c = 0; c < titles.length; c++) {
            w[c] = titles[c].length();
        }
        for (int i = 0; i < list.size(); i++) {
            String[] row = makeRow(i + 1, list.get(i));
            for (int c = 0; c < row.length; c++) {
                if (row[c].length() > w[c]) {
                    w[c] = row[c].length();
                }
            }
        }

        // Build the line made of dashes
        int total = 0;
        for (int c = 0; c < w.length; c++) {
            total = total + w[c] + 3;
        }
        String line = "";
        for (int i = 0; i < total + 1; i++) {
            line = line + "-";
        }

        System.out.println(line);
        printRow(titles, w);
        System.out.println(line);
        for (int i = 0; i < list.size(); i++) {
            printRow(makeRow(i + 1, list.get(i)), w);
        }
        System.out.println(line);
    }

    private static String[] makeRow(int number, FoundItem item) {
        return new String[] {
            String.valueOf(number), item.getItemName(), item.getColour(), item.getLocation(),
            item.getFinder().getName(), item.getFinder().getPhone(), item.getFinder().getEmail()
        };
    }

    private static void printRow(String[] row, int[] w) {
        String text = "|";
        for (int c = 0; c < row.length; c++) {
            text = text + " " + pad(row[c], w[c]) + " |";
        }
        System.out.println(text);
    }
}
