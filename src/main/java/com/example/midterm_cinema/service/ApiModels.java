package com.example.midterm_cinema.service;

import com.example.midterm_cinema.model.Booking;
import com.example.midterm_cinema.model.BookingSeat;
import com.example.midterm_cinema.model.Movie;
import com.example.midterm_cinema.model.MovieStatistics;
import com.example.midterm_cinema.model.Room;
import com.example.midterm_cinema.model.Screening;
import com.example.midterm_cinema.model.Seat;
import com.example.midterm_cinema.model.User;
import com.example.midterm_cinema.model.enums.SeatType;
import com.example.midterm_cinema.model.enums.UserRole;
import com.fasterxml.jackson.databind.JsonNode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Maps REST response DTOs to the view models used by the original FXML controllers.
 */
final class ApiModels {
    private ApiModels() {}

    static Movie movie(JsonNode node) {
        return ApiClient.read(node, Movie.class);
    }

    static Room room(JsonNode node) {
        return ApiClient.read(node, Room.class);
    }

    static Screening screening(JsonNode node) {
        return ApiClient.read(node, Screening.class);
    }

    static Seat seat(JsonNode node) {
        return ApiClient.read(node, Seat.class);
    }

    static User user(JsonNode node) {
        UserRole role = UserRole.valueOf(node.path("role").asText("CUSTOMER"));
        long id = node.path("id").asLong();
        String username = node.path("username").asText();

        return new User(id, username, role);
    }

    static Booking booking(JsonNode node) {
        String title = node.path("movieTitle").asText();
        Movie movie = new Movie(title, "Details available in Encore.", 1, "Cinema", null);
        Room room = new Room(node.path("room").asText());
        LocalDateTime startsAt = LocalDateTime.parse(node.path("startsAt").asText());
        Screening screening =
                new Screening(
                        node.path("screeningId").asLong(),
                        movie,
                        room,
                        startsAt,
                        new BigDecimal("0.01"));

        return Booking.fromApi(
                node.path("id").asLong(),
                node.path("reference").asText(),
                null,
                screening,
                LocalDateTime.parse(node.path("bookedAt").asText()),
                node.path("seatLabels").asText(),
                new BigDecimal(node.path("totalPrice").asText("0")));
    }

    static MovieStatistics statistics(JsonNode node) {
        return new MovieStatistics(
                node.path("title").asText(),
                node.path("bookings").asLong(),
                node.path("tickets").asLong(),
                new BigDecimal(node.path("revenue").asText("0")));
    }

    static BookingSeat ticket(JsonNode node) {
        String title = node.path("movieTitle").asText();
        Movie movie = new Movie(title, "Ticket item", 1, "Cinema", null);
        Room room = new Room(node.path("room").asText());
        LocalDateTime startsAt = LocalDateTime.parse(node.path("startsAt").asText());
        Screening screening =
                new Screening(
                        node.path("screeningId").asLong(),
                        movie,
                        room,
                        startsAt,
                        new BigDecimal("1.00"));

        String label = node.path("seatLabel").asText("A1");
        String row = label.replaceAll("[0-9]", "");
        int number;
        try {
            number = Integer.parseInt(label.replaceAll("\\D", ""));
        } catch (Exception ignored) {
            number = 1;
        }

        Seat seat = new Seat(null, room, row, number, SeatType.NORMAL);
        User user =
                new User(
                        node.path("userId").asLong(),
                        node.path("username").asText(),
                        UserRole.CUSTOMER);
        BigDecimal price = new BigDecimal(node.path("price").asText("0"));
        Booking booking = Booking.fromApi(0L, "", user, screening, startsAt, label, price);

        return BookingSeat.fromApi(node.path("id").asLong(), booking, screening, seat, price);
    }
}
