// MainMenu.java - shows the main menu and calls the right option.
public class MainMenu {

    public static void show() {
        int choice;

        // Keep showing the menu until the user chooses Exit (4)
        do {
            Display.printMainMenu();
            choice = InputHelper.readNumber("Enter your choice (1-4): ");

            switch (choice) {
                case 1:
                    FinderMenu.start();
                    break;
                case 2:
                    OwnerMenu.start();
                    break;
                case 3: // admin only (asks for password)
                    OwnerMenu.viewAll();
                    break;
                case 4:
                    Display.printMessage(Constants.MSG_GOODBYE);
                    break;
                default:
                    Display.printMessage(Constants.MSG_INVALID_CHOICE);
                    break;
            }
        } while (choice != 4);
    }
}
