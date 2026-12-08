package com.example.midterm_cinema.service;
import com.example.midterm_cinema.model.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.*;
/** Administrator operations are authorized and executed by the Spring REST service. */
public class AdminService {
    public List < User > findUsers(User a) {
        List < User > x = new ArrayList < > ();
        for (var n: ApiClient.request("GET", "/admin/users", null)) x.add(ApiModels.user(n));
        return x;
    }

    public List < Movie > findMovies(User a) {
        List < Movie > x = new ArrayList < > ();
        for (var n: ApiClient.request("GET", "/admin/movies", null)) x.add(ApiModels.movie(n));
        return x;
    }

    public List < BookingSeat > findTickets(User a) {
        List < BookingSeat > x = new ArrayList < > ();
        for (var n: ApiClient.request("GET", "/admin/tickets", null)) x.add(ApiModels.ticket(n));
        return x;
    }

    public List < Room > findRooms(User a) {
        List < Room > x = new ArrayList < > ();
        for (var n: ApiClient.request("GET", "/admin/rooms", null)) x.add(ApiModels.room(n));
        return x;
    }

    public Movie createMovie(User a, String title, String synopsis, int duration, String genre, Long roomId, LocalDateTime startsAt, BigDecimal basePrice) {
        Map < String, Object > body = new HashMap < > ();
        body.put("title", title);
        body.put("synopsis", synopsis);
        body.put("durationMinutes", duration);
        body.put("genre", genre);
        body.put("roomId", roomId);
        body.put("startsAt", startsAt);
        body.put("basePrice", basePrice);
        return ApiModels.movie(ApiClient.request("POST", "/admin/movies", body));
    }

    public void editMovie(User a, Long id, String title, String synopsis, int duration, String genre) {
        ApiClient.request("PUT", "/admin/movies/" + id, Map.of("title", title, "synopsis", synopsis, "durationMinutes", duration, "genre", genre));
    }

    public void deleteUser(User a, Long id) {
        ApiClient.request("DELETE", "/admin/users/" + id, null);
    }

    public void deleteMovie(User a, Long id) {
        ApiClient.request("DELETE", "/admin/movies/" + id, null);
    }

    public void deleteTicket(User a, Long id) {
        ApiClient.request("DELETE", "/admin/tickets/" + id, null);
    }
}
