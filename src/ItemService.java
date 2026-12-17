// ItemService.java - the add and search logic.
import java.util.ArrayList;

public class ItemService {

    // Remove "|" so it cannot break the file format
    private static String clean(String text) {
        return text.replace("|", " ").trim();
    }

    // Build a FoundItem from the typed values (cleans the text, sets default location)
    public static FoundItem buildFoundItem(String finderName, String phone, String email,
                                           String itemName, String colour, String location) {
        if (Validator.isEmpty(location)) {
            location = "Not given";
        }
        Person finder = new Person(clean(finderName), phone, email);
        return new FoundItem(clean(itemName), clean(colour), finder, clean(location));
    }

    // Add a new found item and save it in the text file (console program)
    public static void addFoundItem(String finderName, String phone, String email,
                                    String itemName, String colour, String location) {
        FoundItem item = buildFoundItem(finderName, phone, email, itemName, colour, location);
        FileHandler.saveFoundItem(item);
    }

    // Items where BOTH name and colour match (ignore upper/lower case)
    public static ArrayList<FoundItem> findExactMatches(String name, String colour) {
        return findExactMatches(FileHandler.readFoundItems(), name, colour);
    }

    // Same search, but on a list you give (for example a list read from MySQL)
    public static ArrayList<FoundItem> findExactMatches(ArrayList<FoundItem> all, String name, String colour) {
        ArrayList<FoundItem> result = new ArrayList<FoundItem>();
        for (int i = 0; i < all.size(); i++) {
            FoundItem item = all.get(i);
            if (item.getItemName().equalsIgnoreCase(name.trim())
                    && item.getColour().equalsIgnoreCase(colour.trim())) {
                result.add(item);
            }
        }
        return result;
    }

    // Items where only the name matches but the colour is different
    public static ArrayList<FoundItem> findPossibleMatches(String name, String colour) {
        return findPossibleMatches(FileHandler.readFoundItems(), name, colour);
    }

    // Same search, but on a list you give
    public static ArrayList<FoundItem> findPossibleMatches(ArrayList<FoundItem> all, String name, String colour) {
        ArrayList<FoundItem> result = new ArrayList<FoundItem>();
        for (int i = 0; i < all.size(); i++) {
            FoundItem item = all.get(i);
            if (item.getItemName().equalsIgnoreCase(name.trim())
                    && !item.getColour().equalsIgnoreCase(colour.trim())) {
                result.add(item);
            }
        }
        return result;
    }

    // Save the owner's lost request with the search result
    public static void addLostRequest(String name, String colour, String result) {
        String time = java.time.LocalDateTime.now().toString().replace('T', ' ');
        time = time.substring(0, 19); // keep yyyy-MM-dd HH:mm:ss
        LostItem lost = new LostItem(clean(name), clean(colour), time, result);
        FileHandler.saveLostItem(lost);
    }
}
