// InputHelper.java - safe methods to read input from the keyboard.
import java.util.Scanner;

public class InputHelper {
    private static Scanner scanner = new Scanner(System.in);

    // Read one line. If the input has ended (Ctrl+D), stop the program politely.
    private static String readLine() {
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println(Constants.MSG_GOODBYE);
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    // Read text that must not be empty (asks again until the user types something)
    public static String readText(String prompt) {
        String text;
        do {
            System.out.print(prompt);
            text = readLine();
            if (Validator.isEmpty(text)) {
                System.out.println(Constants.MSG_EMPTY);
            }
        } while (Validator.isEmpty(text));
        return text;
    }

    // Read text that can be empty (optional field)
    public static String readOptional(String prompt) {
        System.out.print(prompt);
        return readLine();
    }

    // Read a number. If the user types letters, return -1 instead of crashing.
    public static int readNumber(String prompt) {
        System.out.print(prompt);
        String text = readLine();
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println(Constants.MSG_BAD_NUMBER);
            return -1;
        }
    }

    // Read a phone number and keep asking until it is valid
    public static String readPhone(String prompt) {
        String phone;
        do {
            phone = readText(prompt);
            if (!Validator.isValidPhone(phone)) {
                System.out.println(Constants.MSG_BAD_PHONE);
            }
        } while (!Validator.isValidPhone(phone));
        return phone;
    }

    // Read an email and keep asking until it is valid
    public static String readEmail(String prompt) {
        String email;
        do {
            email = readText(prompt);
            if (!Validator.isValidEmail(email)) {
                System.out.println(Constants.MSG_BAD_EMAIL);
            }
        } while (!Validator.isValidEmail(email));
        return email;
    }
}
