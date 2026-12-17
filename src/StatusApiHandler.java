// StatusApiHandler.java - tells the web page if MySQL is connected.
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

public class StatusApiHandler implements HttpHandler {

    public void handle(HttpExchange ex) throws IOException {
        try {
            DatabaseHandler.setup(); // also creates the tables if they are missing
            Connection con = DatabaseHandler.getConnection();
            con.close();
            WebHelper.sendJson(ex, 200, "{\"connected\":true,\"database\":"
                    + JsonHelper.quote(Constants.DB_NAME) + "}");
        } catch (SQLException e) {
            WebHelper.sendJson(ex, 200, "{\"connected\":false,\"message\":"
                    + JsonHelper.quote(e.getMessage()) + "}");
        }
    }
}
