// StaticFileHandler.java - sends the HTML, CSS and JS files from the "web" folder.
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class StaticFileHandler implements HttpHandler {

    public void handle(HttpExchange ex) throws IOException {
        String path = ex.getRequestURI().getPath();
        if (path.equals("/")) {
            path = "/index.html";
        }

        // Only files inside the web folder are allowed
        File root = new File(Constants.WEB_FOLDER).getCanonicalFile();
        File file = new File(root, path).getCanonicalFile();
        boolean inside = file.getPath().startsWith(root.getPath() + File.separator);

        if (!ex.getRequestMethod().equals("GET") || !inside || !file.isFile()) {
            WebHelper.send(ex, 404, "text/plain; charset=utf-8",
                    "404 - Page not found".getBytes(StandardCharsets.UTF_8));
            return;
        }

        // Choose the content type from the file ending
        String name = file.getName().toLowerCase();
        String type = "application/octet-stream";
        if (name.endsWith(".html")) {
            type = "text/html; charset=utf-8";
        } else if (name.endsWith(".css")) {
            type = "text/css; charset=utf-8";
        } else if (name.endsWith(".js")) {
            type = "text/javascript; charset=utf-8";
        } else if (name.endsWith(".svg")) {
            type = "image/svg+xml";
        }
        WebHelper.send(ex, 200, type, Files.readAllBytes(file.toPath()));
    }
}
