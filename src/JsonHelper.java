// JsonHelper.java - builds small JSON texts by hand (no library needed).
import java.util.ArrayList;

public class JsonHelper {

    // Put text inside quotes and escape special characters
    public static String quote(String text) {
        if (text == null) {
            return "\"\"";
        }
        StringBuilder sb = new StringBuilder("\"");
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '"') {
                sb.append("\\\"");
            } else if (c == '\\') {
                sb.append("\\\\");
            } else if (c == '\n') {
                sb.append("\\n");
            } else if (c == '\r') {
                sb.append("\\r");
            } else if (c == '\t') {
                sb.append("\\t");
            } else if (c < 32) {
                sb.append(' ');
            } else {
                sb.append(c);
            }
        }
        sb.append("\"");
        return sb.toString();
    }

    // One found item as JSON
    public static String item(FoundItem f) {
        return "{\"itemName\":" + quote(f.getItemName())
                + ",\"colour\":" + quote(f.getColour())
                + ",\"location\":" + quote(f.getLocation())
                + ",\"finderName\":" + quote(f.getFinder().getName())
                + ",\"phone\":" + quote(f.getFinder().getPhone())
                + ",\"email\":" + quote(f.getFinder().getEmail()) + "}";
    }

    // A list of found items as a JSON array
    public static String itemList(ArrayList<FoundItem> list) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(item(list.get(i)));
        }
        sb.append("]");
        return sb.toString();
    }

    // An error message as JSON
    public static String error(String message) {
        return "{\"error\":" + quote(message) + "}";
    }
}
