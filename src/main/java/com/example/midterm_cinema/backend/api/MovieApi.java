package com.example.midterm_cinema.backend.api;

import com.example.midterm_cinema.backend.entity.Movie;
import com.example.midterm_cinema.backend.entity.Screening;
import com.example.midterm_cinema.backend.entity.Seat;
import com.example.midterm_cinema.backend.service.BookingService;
import com.example.midterm_cinema.backend.service.CinemaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;

import static com.example.midterm_cinema.backend.api.ApiDtos.SeatView;

@RestController
@RequestMapping("/api")
public class MovieApi {
    private final CinemaService cinemaService;
    private final BookingService bookingService;
    private final ApiSupport apiSupport;

    public MovieApi(
            CinemaService cinemaService,
            BookingService bookingService,
            ApiSupport apiSupport) {
        this.cinemaService = cinemaService;
        this.bookingService = bookingService;
        this.apiSupport = apiSupport;
    }

    @GetMapping("/movies")
    public List<Movie> movies() {
        return cinemaService.findAllMovies();
    }

    @GetMapping("/movies/{id}")
    public Movie movie(@PathVariable Long id) {
        return apiSupport.findMovie(id);
    }

    @GetMapping("/movies/{id}/screenings")
    public List<Screening> screenings(@PathVariable Long id) {
        return cinemaService.findUpcoming(id);
    }

    @GetMapping("/screenings/{id}/seats")
    public List<SeatView> seats(@PathVariable Long id) {
        var screening = apiSupport.findScreening(id);
        Set<Long> reservedSeatIds = bookingService.reservedSeats(id);

        return cinemaService.findSeats(screening.getRoom().getId()).stream()
                .map(
                        seat ->
                                new SeatView(
                                        seat.getId(),
                                        seat.getRowLabel(),
                                        seat.getSeatNumber(),
                                        seat.getType(),
                                        seat.getLabel(),
                                        reservedSeatIds.contains(seat.getId())))
                .toList();
    }

    @GetMapping("/screenings/{id}/reserved-seats")
    public Set<Long> reservedSeats(@PathVariable Long id) {
        return bookingService.reservedSeats(id);
    }

    @GetMapping("/rooms/{id}/seats")
    public List<Seat> roomSeats(@PathVariable Long id) {
        return cinemaService.findSeats(id);
    }
}
