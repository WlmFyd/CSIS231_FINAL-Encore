package com.example.midterm_cinema.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Booking {
    private Long id;

    private String reference;

    private User user;

    private Screening screening;

    private LocalDateTime bookedAt;

    private List<BookingSeat> seats = new ArrayList<>();
    private transient String apiSeatLabels;
    private transient BigDecimal apiTotalPrice;

    public Booking() {}

    public Booking(User user, Screening screening) {
        this.user = user;
        this.screening = screening;
        this.bookedAt = LocalDateTime.now();
        this.reference = UUID.randomUUID().toString();
    }

    public static Booking fromApi(Long id,String reference,User user,Screening screening,LocalDateTime bookedAt,String labels,BigDecimal total){Booking b=new Booking(user,screening);b.id=id;b.reference=reference;b.bookedAt=bookedAt;b.apiSeatLabels=labels;b.apiTotalPrice=total;return b;}

    public Long getId() {
        return id;
    }

    public String getReference() {
        return reference;
    }

    public User getUser() {
        return user;
    }

    public Screening getScreening() {
        return screening;
    }

    public LocalDateTime getBookedAt() {
        return bookedAt;
    }

    public List<BookingSeat> getSeats() {
        return new ArrayList<>(seats);
    }

    public void addSeat(Seat seat, BigDecimal price) {
        seats.add(new BookingSeat(this, screening, seat, price));
    }

    public void removeSeat(BookingSeat ticket) {
        seats.remove(ticket);
    }

    public String getMovieTitle() {
        return screening.getMovie().getTitle();
    }

    public BigDecimal getTotalPrice() {
        if(apiTotalPrice!=null)return apiTotalPrice;
        BigDecimal total = BigDecimal.ZERO;
        for (BookingSeat ticket : seats) {
            total = total.add(ticket.getPrice());
        }
        return total;
    }

    public String getSeatLabels() {
        if(apiSeatLabels!=null)return apiSeatLabels;
        List<String> labels = new ArrayList<>();
        for (BookingSeat ticket : seats) {
            labels.add(ticket.getSeat().getLabel());
        }
        return String.join(", ", labels);
    }
}
