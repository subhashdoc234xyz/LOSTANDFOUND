// AdminApiHandler.java - web API that lists all found items for the admin.
//   POST /api/admin/items (password) -> all items, or 401 if the password is wrong
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;

public class AdminApiHandler implements HttpHandler {

    public void handle(HttpExchange ex) throws IOException {
        if (!ex.getRequestMethod().equals("POST")) {
            WebHelper.sendJson(ex, 405, JsonHelper.error("Method not allowed"));
            return;
        }

        HashMap<String, String> form = WebHelper.readForm(ex);
        String password = WebHelper.get(form, "password");

        // Check the password on the server
        if (!AdminAuth.isCorrect(password)) {
            try {
                Thread.sleep(700); // small delay makes password guessing slow
            } catch (InterruptedException e) {
                // nothing to do
            }
            WebHelper.sendJson(ex, 401, JsonHelper.error(Constants.MSG_WRONG_PASSWORD));
            return;
        }

        try {
            WebHelper.sendJson(ex, 200, JsonHelper.itemList(DatabaseHandler.readFoundItems()));
        } catch (SQLException e) {
            WebHelper.sendJson(ex, 500, JsonHelper.error("Database error: " + e.getMessage()));
        }
    }
}
