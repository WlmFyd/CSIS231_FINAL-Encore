package com.example.midterm_cinema;

import javafx.application.Application;
import com.example.midterm_cinema.backend.CinemaServer;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/** Plain Java entry point for IntelliJ's standard Run/Debug action. */
public final class Launcher {
    private Launcher() {}

    public static void main(String[] args) {
        ConfigurableApplicationContext localApi = null;
        if (!apiIsRunning()) {
            localApi = SpringApplication.run(CinemaServer.class, args);
        }
        try {
            Application.launch(EncoreApp.class, args);
        } finally {
            if (localApi != null) localApi.close();
        }
    }

    private static boolean apiIsRunning() {
        String base = System.getProperty("encore.api", System.getenv().getOrDefault("ENCORE_API", "http://localhost:8081/api"));
        try {
            var request = HttpRequest.newBuilder(URI.create(base + "/movies"))
                    .timeout(Duration.ofSeconds(2)).GET().build();
            var response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == 200 && response.body().stripLeading().startsWith("[");
        } catch (Exception ignored) {
            return false;
        }
    }
}
