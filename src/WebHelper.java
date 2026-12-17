// WebHelper.java - small helper methods for the web server.
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

public class WebHelper {

    // Send bytes back to the browser
    public static void send(HttpExchange ex, int code, String contentType, byte[] data) throws IOException {
        ex.getResponseHeaders().set("Content-Type", contentType);
        ex.getResponseHeaders().set("Cache-Control", "no-store");
        ex.sendResponseHeaders(code, data.length);
        OutputStream os = ex.getResponseBody();
        os.write(data);
        os.close();
    }

    // Send JSON text back to the browser
    public static void sendJson(HttpExchange ex, int code, String json) throws IOException {
        send(ex, code, "application/json; charset=utf-8", json.getBytes(StandardCharsets.UTF_8));
    }

    // Read the form data sent by the browser (name=value&name2=value2)
    public static HashMap<String, String> readForm(HttpExchange ex) throws IOException {
        HashMap<String, String> map = new HashMap<String, String>();
        byte[] bytes = ex.getRequestBody().readNBytes(20000); // limit the size
        String body = new String(bytes, StandardCharsets.UTF_8);
        String[] pairs = body.split("&");
        for (int i = 0; i < pairs.length; i++) {
            String[] parts = pairs[i].split("=", 2);
            if (parts.length == 2) {
                String key = URLDecoder.decode(parts[0], StandardCharsets.UTF_8);
                String value = URLDecoder.decode(parts[1], StandardCharsets.UTF_8);
                map.put(key, value.trim());
            }
        }
        return map;
    }

    // Get a value from the form (empty text if missing)
    public static String get(HashMap<String, String> form, String key) {
        String value = form.get(key);
        return value == null ? "" : value;
    }
}
