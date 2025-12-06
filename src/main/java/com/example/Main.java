package com.example;
import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.grizzly.http.server.CLStaticHttpHandler;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import java.io.IOException;
import java.net.URI;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());
    public static final String BASE_URI = "http://localhost:8080/";

    public static void main(String[] args) {
        LOGGER.info("Starting server...");

        // Configurer Jersey REST
        final ResourceConfig rc = new ResourceConfig().packages("rest");

        // Créer le serveur pour REST + fichiers statiques
        HttpServer server = GrizzlyHttpServerFactory.createHttpServer(URI.create(BASE_URI + "api/"), rc, false);

        // Servir fichiers statiques depuis src/main/resources/static
        CLStaticHttpHandler staticHandler = new CLStaticHttpHandler(Main.class.getClassLoader(), "static/");
        server.getServerConfiguration().addHttpHandler(staticHandler, "/");

        try {
            server.start();
            LOGGER.info("Server started at " + BASE_URI);
            LOGGER.info("API REST available at " + BASE_URI + "api/bugs");
            LOGGER.info("Web interface available at " + BASE_URI + "index.html");

            System.in.read();
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error starting server", e);
        } finally {
            server.shutdownNow();
            LOGGER.info("Server stopped.");
        }
    }
}





