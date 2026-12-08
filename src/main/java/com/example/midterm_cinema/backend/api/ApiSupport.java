package com.example.midterm_cinema.backend.api;

import com.example.midterm_cinema.backend.config.HibernateUtil;
import com.example.midterm_cinema.backend.entity.Booking;
import com.example.midterm_cinema.backend.entity.Movie;
import com.example.midterm_cinema.backend.entity.Screening;
import com.example.midterm_cinema.backend.entity.User;
import org.hibernate.Session;
import org.springframework.stereotype.Component;

import java.security.Principal;
import java.util.NoSuchElementException;

import static com.example.midterm_cinema.backend.api.ApiDtos.BookingView;
import static com.example.midterm_cinema.backend.api.ApiDtos.UserView;

/** Shared lookups and response mapping used by the focused API controllers. */
@Component
public class ApiSupport {
    public User user(Principal principal) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            User user =
                    session.createQuery("from User where username=:n", User.class)
                            .setParameter("n", principal.getName())
                            .uniqueResult();
            if (user == null) {
                throw new NoSuchElementException("Account not found");
            }
            return user;
        }
    }

    public Movie findMovie(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Movie movie = session.get(Movie.class, id);
            if (movie == null) {
                throw new NoSuchElementException("Movie not found");
            }
            return movie;
        }
    }

    public Screening findScreening(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Screening screening =
                    session.createQuery(
                                    "from Screening s join fetch s.movie join fetch s.room where s.id=:id",
                                    Screening.class)
                            .setParameter("id", id)
                            .uniqueResult();
            if (screening == null) {
                throw new NoSuchElementException("Screening not found");
            }
            return screening;
        }
    }

    public UserView userView(User user) {
        return new UserView(user.getId(), user.getUsername(), user.getRole().name());
    }

    public BookingView bookingView(Booking booking) {
        return new BookingView(
                booking.getId(),
                booking.getReference(),
                booking.getMovieTitle(),
                booking.getScreening().getId(),
                booking.getScreening().getStartsAt(),
                booking.getScreening().getRoom().getName(),
                booking.getSeatLabels(),
                booking.getSeats().size(),
                booking.getTotalPrice(),
                booking.getBookedAt());
    }
}
