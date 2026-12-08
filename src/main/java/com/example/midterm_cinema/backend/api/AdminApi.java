package com.example.midterm_cinema.backend.api;

import com.example.midterm_cinema.backend.entity.BookingSeat;
import com.example.midterm_cinema.backend.entity.Movie;
import com.example.midterm_cinema.backend.entity.Room;
import com.example.midterm_cinema.backend.entity.User;
import com.example.midterm_cinema.backend.service.AdminService;
import com.example.midterm_cinema.backend.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

import static com.example.midterm_cinema.backend.api.ApiDtos.CreateUserRequest;
import static com.example.midterm_cinema.backend.api.ApiDtos.MovieRequest;
import static com.example.midterm_cinema.backend.api.ApiDtos.TicketView;
import static com.example.midterm_cinema.backend.api.ApiDtos.UserView;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminApi {
    private final AdminService adminService;
    private final AuthService authService;
    private final ApiSupport apiSupport;

    public AdminApi(
            AdminService adminService,
            AuthService authService,
            ApiSupport apiSupport) {
        this.adminService = adminService;
        this.authService = authService;
        this.apiSupport = apiSupport;
    }

    @GetMapping("/users")
    public List<UserView> users(Principal principal) {
        return adminService.findUsers(apiSupport.user(principal)).stream()
                .map(apiSupport::userView)
                .toList();
    }

    @PostMapping("/users")
    public ResponseEntity<UserView> createUser(
            @RequestBody CreateUserRequest request,
            Principal principal) {
        User created =
                authService.createUser(
                        apiSupport.user(principal),
                        request.username(),
                        request.password(),
                        request.role());
        return ResponseEntity.status(201)
                .body(apiSupport.userView(created));
    }

    @GetMapping("/movies")
    public List<Movie> movies(Principal principal) {
        return adminService.findMovies(apiSupport.user(principal));
    }

    @GetMapping("/rooms")
    public List<Room> rooms(Principal principal) {
        return adminService.findRooms(apiSupport.user(principal));
    }

    @GetMapping("/tickets")
    public List<TicketView> tickets(Principal principal) {
        return adminService.findTickets(apiSupport.user(principal)).stream()
                .map(this::toTicketView)
                .toList();
    }

    @PostMapping("/movies")
    public ResponseEntity<Movie> createMovie(
            @RequestBody MovieRequest request,
            Principal principal) {
        Movie created =
                adminService.createMovie(
                        apiSupport.user(principal),
                        request.title(),
                        request.synopsis(),
                        request.durationMinutes(),
                        request.genre(),
                        request.roomId(),
                        request.startsAt(),
                        request.basePrice());
        return ResponseEntity.status(201).body(created);
    }

    @PutMapping("/movies/{id}")
    public ResponseEntity<?> updateMovie(
            @PathVariable Long id,
            @RequestBody MovieRequest request,
            Principal principal) {
        adminService.editMovie(
                apiSupport.user(principal),
                id,
                request.title(),
                request.synopsis(),
                request.durationMinutes(),
                request.genre());
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/movies/{id}")
    public ResponseEntity<?> deleteMovie(@PathVariable Long id, Principal principal) {
        adminService.deleteMovie(apiSupport.user(principal), id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id, Principal principal) {
        adminService.deleteUser(apiSupport.user(principal), id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/tickets/{id}")
    public ResponseEntity<?> deleteTicket(@PathVariable Long id, Principal principal) {
        adminService.deleteTicket(apiSupport.user(principal), id);
        return ResponseEntity.noContent().build();
    }

    private TicketView toTicketView(BookingSeat ticket) {
        return new TicketView(
                ticket.getId(),
                ticket.getBooking().getUser().getUsername(),
                ticket.getBooking().getUser().getId(),
                ticket.getScreening().getMovie().getTitle(),
                ticket.getScreening().getId(),
                ticket.getScreening().getStartsAt(),
                ticket.getScreening().getRoom().getName(),
                ticket.getSeat().getLabel(),
                ticket.getPrice());
    }
}
