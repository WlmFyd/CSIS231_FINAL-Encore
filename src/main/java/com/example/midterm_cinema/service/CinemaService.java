package com.example.midterm_cinema.service;
import com.example.midterm_cinema.model.*;
import java.util.*;
import java.util.Locale;
/** Movie data and reports are fetched from the Spring REST API. */
public class CinemaService {
    public List < Movie > findAllMovies() {
        List < Movie > out = new ArrayList < > ();
        for (var n: ApiClient.request("GET", "/movies", null)) out.add(ApiModels.movie(n));
        return out;
    }

    public List < Movie > filterMovies(List < Movie > movies, String search, String genre) {
        String q = search == null ? "" : search.trim().toLowerCase(Locale.ROOT);
        List < Movie > out = new ArrayList < > ();
        for (Movie m: movies)
            if (m.getTitle().toLowerCase(Locale.ROOT).contains(q) && (genre == null || genre.equals("All genres") || genre.equals(m.getGenre()))) out.add(m);
        return out;
    }

    public List < Screening > findUpcoming(Long movieId) {
        List < Screening > out = new ArrayList < > ();
        for (var n: ApiClient.request("GET", "/movies/" + movieId + "/screenings", null)) out.add(ApiModels.screening(n));
        return out;
    }

    public List < Seat > findSeats(Long roomId) {
        List < Seat > out = new ArrayList < > ();
        for (var n: ApiClient.request("GET", "/rooms/" + roomId + "/seats", null)) out.add(ApiModels.seat(n));
        return out;
    }

    public List < MovieStatistics > findMovieStatistics(User user) {
        List < MovieStatistics > out = new ArrayList < > ();
        for (var n: ApiClient.request("GET", "/reports/movie-performance", null)) out.add(ApiModels.statistics(n));
        return out;
    }
}
