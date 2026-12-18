// AdminAuth.java - checks the admin password.
// The password itself is read from the .env file (ADMIN_PASSWORD).
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class AdminAuth {

    // True only if the typed password is exactly the admin password
    public static boolean isCorrect(String typed) {
        if (typed == null) {
            return false;
        }
        byte[] a = typed.getBytes(StandardCharsets.UTF_8);
        byte[] b = Constants.ADMIN_PASSWORD.getBytes(StandardCharsets.UTF_8);
        return MessageDigest.isEqual(a, b); // compares every byte, safe against timing tricks
    }
}
