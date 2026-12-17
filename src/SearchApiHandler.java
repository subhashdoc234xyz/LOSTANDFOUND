// SearchApiHandler.java - web API for the owner search.
//   POST /api/search (itemName, colour) -> FOUND, POSSIBLE or NOT FOUND
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

public class SearchApiHandler implements HttpHandler {

    public void handle(HttpExchange ex) throws IOException {
        if (!ex.getRequestMethod().equals("POST")) {
            WebHelper.sendJson(ex, 405, JsonHelper.error("Method not allowed"));
            return;
        }
        try {
            HashMap<String, String> form = WebHelper.readForm(ex);
            String name = WebHelper.get(form, "itemName");
            String colour = WebHelper.get(form, "colour");

            if (Validator.isEmpty(name) || Validator.isEmpty(colour)) {
                WebHelper.sendJson(ex, 400, JsonHelper.error(Constants.MSG_EMPTY));
                return;
            }
            if (Validator.isTooLong(name, 100) || Validator.isTooLong(colour, 100)) {
                WebHelper.sendJson(ex, 400, JsonHelper.error("Some text is too long. Please shorten it."));
                return;
            }

            // Search the items saved in MySQL
            ArrayList<FoundItem> all = DatabaseHandler.readFoundItems();
            ArrayList<FoundItem> exact = ItemService.findExactMatches(all, name, colour);
            ArrayList<FoundItem> possible = ItemService.findPossibleMatches(all, name, colour);

            String status;
            String message;
            ArrayList<FoundItem> matches;
            if (exact.size() > 0) {
                status = "FOUND";
                message = Constants.MSG_FOUND;
                matches = exact;
            } else if (possible.size() > 0) {
                status = "POSSIBLE";
                message = Constants.MSG_POSSIBLE;
                matches = possible;
            } else {
                status = "NOT FOUND";
                message = Constants.MSG_NOT_FOUND;
                matches = new ArrayList<FoundItem>();
            }

            // Save the lost request
            DatabaseHandler.saveLostRequest(name, colour, status);

            WebHelper.sendJson(ex, 200, "{\"status\":" + JsonHelper.quote(status)
                    + ",\"message\":" + JsonHelper.quote(message)
                    + ",\"matches\":" + JsonHelper.itemList(matches) + "}");
        } catch (SQLException e) {
            WebHelper.sendJson(ex, 500, JsonHelper.error("Database error: " + e.getMessage()));
        }
    }
}
