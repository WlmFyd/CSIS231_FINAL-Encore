package com.example.midterm_cinema.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Screening {
    private Long id;

    private Movie movie;

    private Room room;

    private LocalDateTime startsAt;

    private BigDecimal basePrice;

    public Screening() {}

    public Screening(Movie movie, Room room, LocalDateTime startsAt, BigDecimal basePrice) {
        if (basePrice == null || basePrice.signum() <= 0)
            throw new IllegalArgumentException("Ticket price must be positive.");
        this.movie = movie;
        this.room = room;
        this.startsAt = startsAt;
        this.basePrice = basePrice;
    }

    public Screening(Long id,Movie movie,Room room,LocalDateTime startsAt,BigDecimal basePrice){this(movie,room,startsAt,basePrice);this.id=id;}

    public Long getId() {
        return id;
    }

    public Movie getMovie() {
        return movie;
    }

    public Room getRoom() {
        return room;
    }

    public LocalDateTime getStartsAt() {
        return startsAt;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    @Override
    public String toString() {
        return startsAt.format(DateTimeFormatter.ofPattern("EEE, dd MMM • HH:mm"))
                + "  |  "
                + room.getName()
                + "  |  $"
                + basePrice;
    }
}
