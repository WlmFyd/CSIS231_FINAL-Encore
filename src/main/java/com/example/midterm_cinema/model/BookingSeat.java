package com.example.midterm_cinema.model;

import java.math.BigDecimal;

public class BookingSeat {
    private Long id;

    private Booking booking;

    private Screening screening;

    private Seat seat;

    private BigDecimal price;

    public BookingSeat() {}

    BookingSeat(Booking booking, Screening screening, Seat seat, BigDecimal price) {
        this.booking = booking;
        this.screening = screening;
        this.seat = seat;
        this.price = price;
    }

    public static BookingSeat fromApi(Long id,Booking booking,Screening screening,Seat seat,BigDecimal price){BookingSeat ticket=new BookingSeat(booking,screening,seat,price);ticket.id=id;return ticket;}

    public Long getId() {
        return id;
    }

    public Booking getBooking() {
        return booking;
    }

    public Screening getScreening() {
        return screening;
    }

    public Seat getSeat() {
        return seat;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
