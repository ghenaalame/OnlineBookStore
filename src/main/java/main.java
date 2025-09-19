
import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import java.io.IOException;
import java.net.URI;

public class main {
    //Base uri where the server will listen
    public static final String BASE_URI = "http://localhost:8080/api/";

    public static HttpServer startServer(){
        //Scan your rest resources
        final ResourceConfig rc = new ResourceConfig().packages("resource");
        return GrizzlyHttpServerFactory.createHttpServer(URI.create(BASE_URI),rc);
    }

    public static void main(String [] args) throws IOException{
        final HttpServer server = startServer();
        System.out.println("Server started at " + BASE_URI);
        System.out.println("Press enter to stop...");
        System.in.read();
        server.shutdownNow();

    }
}
