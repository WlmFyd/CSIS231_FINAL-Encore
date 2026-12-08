package com.example.midterm_cinema.backend.api;

import com.example.midterm_cinema.backend.service.CinemaService;
import com.example.midterm_cinema.model.MovieStatistics;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.Principal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@PreAuthorize("hasRole('ADMIN')")
public class ReportApi {
    private final CinemaService cinemaService;
    private final ApiSupport apiSupport;

    public ReportApi(CinemaService cinemaService, ApiSupport apiSupport) {
        this.cinemaService = cinemaService;
        this.apiSupport = apiSupport;
    }

    @GetMapping("/movie-performance")
    public List<MovieStatistics> performance(Principal principal) {
        return cinemaService.findMovieStatistics(apiSupport.user(principal));
    }

    @GetMapping("/overview")
    public Map<String, Object> overview(Principal principal) {
        List<MovieStatistics> rows =
                cinemaService.findMovieStatistics(apiSupport.user(principal));
        long ticketCount = rows.stream().mapToLong(MovieStatistics::getTickets).sum();
        BigDecimal revenue =
                rows.stream()
                        .map(MovieStatistics::getRevenue)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal averageTicketRevenue = calculateAverageTicketRevenue(revenue, ticketCount);
        String topMovie = findTopMovie(rows);

        return Map.of(
                "movies", rows.size(),
                "bookings", rows.stream().mapToLong(MovieStatistics::getBookings).sum(),
                "tickets", ticketCount,
                "revenue", revenue,
                "averageTicketRevenue", averageTicketRevenue,
                "topMovie", topMovie);
    }

    private BigDecimal calculateAverageTicketRevenue(BigDecimal revenue, long ticketCount) {
        if (ticketCount == 0) {
            return BigDecimal.ZERO;
        }
        return revenue.divide(BigDecimal.valueOf(ticketCount), 2, RoundingMode.HALF_UP);
    }

    private String findTopMovie(List<MovieStatistics> rows) {
        return rows.stream()
                .max(Comparator.comparingLong(MovieStatistics::getTickets))
                .map(MovieStatistics::getTitle)
                .orElse("—");
    }
}
