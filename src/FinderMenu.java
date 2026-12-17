// FinderMenu.java - the flow for a person who FOUND an item.
public class FinderMenu {

    public static void start() {
        Display.printHeading("I FOUND AN ITEM");

        // Ask for the details (phone and email are checked)
        String name = InputHelper.readText("Your name: ");
        String phone = InputHelper.readPhone("Your phone number (10 digits): ");
        String email = InputHelper.readEmail("Your email: ");
        String item = InputHelper.readText("Item name (e.g. wallet): ");
        String colour = InputHelper.readText("Item colour: ");
        String location = InputHelper.readOptional("Where was it found? (optional, press Enter to skip): ");

        // Save it
        ItemService.addFoundItem(name, phone, email, item, colour, location);
        Display.printMessage(Constants.MSG_SAVED);
    }
}
