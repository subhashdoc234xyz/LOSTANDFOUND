// WebServer.java - starts a small web server using only the built-in Java server.
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;

public class WebServer {

    public static void start() throws IOException {
        // "localhost" only: the page can be opened only on this computer
        InetSocketAddress address = new InetSocketAddress(InetAddress.getLoopbackAddress(), Constants.WEB_PORT);
        HttpServer server = HttpServer.create(address, 0);

        // Connect each web address to the class that handles it
        server.createContext("/", new StaticFileHandler());
        server.createContext("/api/status", new StatusApiHandler());
        server.createContext("/api/found", new FoundApiHandler());
        server.createContext("/api/search", new SearchApiHandler());
        server.createContext("/api/admin/items", new AdminApiHandler());

        server.start();
    }
}
