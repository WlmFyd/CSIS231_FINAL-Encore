package com.example.midterm_cinema.backend.api;

import com.example.midterm_cinema.backend.config.HibernateUtil;
import com.example.midterm_cinema.backend.entity.Booking;
import com.example.midterm_cinema.backend.service.BookingService;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;
import java.util.Map;

import static com.example.midterm_cinema.backend.api.ApiDtos.AdminBookingRequest;
import static com.example.midterm_cinema.backend.api.ApiDtos.BookingRequest;
import static com.example.midterm_cinema.backend.api.ApiDtos.BookingView;

@RestController
@RequestMapping("/api")
public class BookingApi {
    private final BookingService bookingService;
    private final ApiSupport apiSupport;

    public BookingApi(BookingService bookingService, ApiSupport apiSupport) {
        this.bookingService = bookingService;
        this.apiSupport = apiSupport;
    }

    @PostMapping("/bookings")
    public ResponseEntity<BookingView> book(
            @RequestBody BookingRequest request,
            Principal principal) {
        Booking created =
                bookingService.book(
                        apiSupport.user(principal),
                        request.screeningId(),
                        request.seatIds());
        return ResponseEntity.status(201)
                .body(apiSupport.bookingView(created));
    }

    @GetMapping("/bookings/mine")
    public List<BookingView> myBookings(Principal principal) {
        return bookingService.findMyBookings(apiSupport.user(principal)).stream()
                .map(apiSupport::bookingView)
                .toList();
    }

    @DeleteMapping("/bookings/{id}")
    public ResponseEntity<?> cancelBooking(
            @PathVariable Long id,
            Principal principal) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Booking existing = session.get(Booking.class, id);

            if (existing == null
                    || !existing.getUser().getUsername().equals(principal.getName())) {
                transaction.rollback();
                return ResponseEntity.status(404)
                        .body(Map.of("error", "Booking not found."));
            }

            session.remove(existing);
            transaction.commit();
            return ResponseEntity.noContent().build();
        }
    }

    @PostMapping("/admin/bookings")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookingView> bookForCustomer(
            @RequestBody AdminBookingRequest request,
            Principal principal) {
        Booking created =
                bookingService.bookForUser(
                        apiSupport.user(principal),
                        request.userId(),
                        request.screeningId(),
                        request.seatIds());
        return ResponseEntity.status(201)
                .body(apiSupport.bookingView(created));
    }
}
