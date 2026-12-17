// Validator.java - checks if the user's input is correct.
public class Validator {

    // True if the text is null or only spaces
    public static boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }

    // True if the text is longer than the allowed length
    public static boolean isTooLong(String text, int max) {
        return text != null && text.length() > max;
    }

    // Phone must be exactly 10 digits
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.length() != 10) {
            return false;
        }
        for (int i = 0; i < phone.length(); i++) {
            char c = phone.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    // Email must contain @ and . (and the dot must come after the @)
    public static boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }
        int at = email.indexOf('@');
        int dot = email.lastIndexOf('.');
        if (at <= 0) {
            return false;
        } else if (dot < at + 2) {
            return false;
        } else if (dot == email.length() - 1) {
            return false;
        } else if (email.contains(" ") || email.contains("|")) {
            return false;
        }
        return true;
    }
}
