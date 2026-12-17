// OwnerMenu.java - the flow for a person who LOST an item.
import java.util.ArrayList;

public class OwnerMenu {

    public static void start() {
        Display.printHeading("I LOST AN ITEM");

        String name = InputHelper.readText("Lost item name: ");
        String colour = InputHelper.readText("Item colour: ");

        ArrayList<FoundItem> exact = ItemService.findExactMatches(name, colour);
        ArrayList<FoundItem> possible = ItemService.findPossibleMatches(name, colour);
        String result;

        if (exact.size() > 0) {
            // Name and colour both match
            Display.printMessage(Constants.MSG_FOUND);
            System.out.println("Please contact the finder:");
            System.out.println();
            Display.printContactList(exact);
            result = "FOUND";
        } else if (possible.size() > 0) {
            // Only the name matches
            Display.printMessage(Constants.MSG_POSSIBLE);
            System.out.println("You can check with the finder:");
            System.out.println();
            Display.printContactList(possible);
            result = "POSSIBLE";
        } else {
            // Nothing matches
            Display.printMessage(Constants.MSG_NOT_FOUND);
            result = "NOT FOUND";
        }

        // Save the request in the lost items file
        ItemService.addLostRequest(name, colour, result);
    }

    // Option 3 - show all found items in a table (admin password needed)
    public static void viewAll() {
        Display.printHeading("ALL FOUND ITEMS (ADMIN ONLY)");

        // The admin has 3 tries to type the password
        boolean allowed = false;
        int tries = 0;
        while (!allowed && tries < 3) {
            String typed = InputHelper.readText("Enter admin password: ");
            if (AdminAuth.isCorrect(typed)) {
                allowed = true;
            } else {
                tries++;
                System.out.println(Constants.MSG_WRONG_PASSWORD);
            }
        }
        if (!allowed) {
            return; // go back to the main menu
        }

        ArrayList<FoundItem> all = FileHandler.readFoundItems();
        if (all.size() == 0) {
            Display.printMessage(Constants.MSG_NO_ITEMS);
        } else {
            Display.printTable(all);
        }
    }
}
