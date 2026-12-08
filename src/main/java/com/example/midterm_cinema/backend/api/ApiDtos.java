package com.example.midterm_cinema.backend.api;

import com.example.midterm_cinema.model.enums.SeatType;
import com.example.midterm_cinema.model.enums.UserRole;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/** Request and response shapes shared by the REST controllers. */
public final class ApiDtos {
    private ApiDtos() {}

    public record Credentials(String username, String password) {}

    public record BookingRequest(Long screeningId, List<Long> seatIds) {}

    public record AdminBookingRequest(Long userId, Long screeningId, List<Long> seatIds) {}

    public record MovieRequest(
            String title,
            String synopsis,
            int durationMinutes,
            String genre,
            Long roomId,
            LocalDateTime startsAt,
            BigDecimal basePrice) {}

    public record SeatView(
            Long id,
            String rowLabel,
            int seatNumber,
            SeatType type,
            String label,
            boolean reserved) {}

    public record BookingView(
            Long id,
            String reference,
            String movieTitle,
            Long screeningId,
            LocalDateTime startsAt,
            String room,
            String seatLabels,
            int ticketCount,
            BigDecimal totalPrice,
            LocalDateTime bookedAt) {}

    public record TicketView(
            Long id,
            String username,
            Long userId,
            String movieTitle,
            Long screeningId,
            LocalDateTime startsAt,
            String room,
            String seatLabel,
            BigDecimal price) {}

    public record UserView(Long id, String username, String role) {}

    public record CreateUserRequest(String username, String password, UserRole role) {}
}
