// FoundApiHandler.java - web API for found items.
//   POST /api/found -> save a new found item
// (Viewing all items is only for the admin: see AdminApiHandler)
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;

public class FoundApiHandler implements HttpHandler {

    public void handle(HttpExchange ex) throws IOException {
        try {
            if (ex.getRequestMethod().equals("POST")) {
                addItem(ex);
            } else {
                // Listing all items is only allowed for the admin (see AdminApiHandler)
                WebHelper.sendJson(ex, 405, JsonHelper.error("Method not allowed"));
            }
        } catch (SQLException e) {
            WebHelper.sendJson(ex, 500, JsonHelper.error("Database error: " + e.getMessage()));
        }
    }

    // Check the typed values, then save them in MySQL
    private void addItem(HttpExchange ex) throws IOException, SQLException {
        HashMap<String, String> form = WebHelper.readForm(ex);
        String name = WebHelper.get(form, "finderName");
        String phone = WebHelper.get(form, "phone");
        String email = WebHelper.get(form, "email");
        String item = WebHelper.get(form, "itemName");
        String colour = WebHelper.get(form, "colour");
        String location = WebHelper.get(form, "location");

        // Validation (same rules as the console program)
        if (Validator.isEmpty(name) || Validator.isEmpty(item) || Validator.isEmpty(colour)
                || Validator.isEmpty(phone) || Validator.isEmpty(email)) {
            WebHelper.sendJson(ex, 400, JsonHelper.error(Constants.MSG_EMPTY));
        } else if (!Validator.isValidPhone(phone)) {
            WebHelper.sendJson(ex, 400, JsonHelper.error(Constants.MSG_BAD_PHONE));
        } else if (!Validator.isValidEmail(email)) {
            WebHelper.sendJson(ex, 400, JsonHelper.error(Constants.MSG_BAD_EMAIL));
        } else if (Validator.isTooLong(name, 100) || Validator.isTooLong(item, 100)
                || Validator.isTooLong(colour, 100) || Validator.isTooLong(email, 100)
                || Validator.isTooLong(location, 200)) {
            WebHelper.sendJson(ex, 400, JsonHelper.error("Some text is too long. Please shorten it."));
        } else {
            FoundItem found = ItemService.buildFoundItem(name, phone, email, item, colour, location);
            DatabaseHandler.saveFoundItem(found);
            WebHelper.sendJson(ex, 200, "{\"message\":" + JsonHelper.quote(Constants.MSG_SAVED) + "}");
        }
    }
}
