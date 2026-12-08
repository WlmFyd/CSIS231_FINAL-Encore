package com.example.midterm_cinema.service;
import com.example.midterm_cinema.model.*;
import com.example.midterm_cinema.model.enums.SeatType;
import java.math.*;
import java.util.*;
/** Reservation operations use the backend API; price display is a client-side calculation only. */
public class BookingService {
    public BigDecimal price(BigDecimal basePrice, SeatType type) {
        return basePrice.multiply(type.getMultiplier()).setScale(2, RoundingMode.HALF_UP);
    }

    public Set < Long > reservedSeats(Long screeningId) {
        Set < Long > ids = new HashSet < > ();
        for (var n: ApiClient.request("GET", "/screenings/" + screeningId + "/reserved-seats", null)) ids.add(n.asLong());
        return ids;
    }

    public Booking book(User currentUser, Long screeningId, List < Long > seatIds) {
        var n = ApiClient.request("POST", "/bookings", Map.of("screeningId", screeningId, "seatIds", seatIds));
        return ApiModels.booking(n);
    }

    public Booking bookForUser(User administrator, Long customerId, Long screeningId, List < Long > seatIds) {
        var n = ApiClient.request("POST", "/admin/bookings", Map.of("userId", customerId, "screeningId", screeningId, "seatIds", seatIds));
        return ApiModels.booking(n);
    }

    public List < Booking > findMyBookings(User user) {
        List < Booking > out = new ArrayList < > ();
        for (var n: ApiClient.request("GET", "/bookings/mine", null)) out.add(ApiModels.booking(n));
        return out;
    }
}
