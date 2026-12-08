package com.example.midterm_cinema.model;

import com.example.midterm_cinema.model.enums.SeatType;

public class Seat {
    private Long id;

    private Room room;

    private String rowLabel;

    private int seatNumber;

    private SeatType type;

    public Seat() {}

    public Seat(Room room, String rowLabel, int seatNumber, SeatType type) {
        this.room = room;
        this.rowLabel = rowLabel;
        this.seatNumber = seatNumber;
        this.type = type;
    }

    public Seat(Long id,Room room,String rowLabel,int seatNumber,SeatType type){this(room,rowLabel,seatNumber,type);this.id=id;}

    public Long getId() {
        return id;
    }

    public Room getRoom() {
        return room;
    }

    public String getRowLabel() {
        return rowLabel;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public SeatType getType() {
        return type;
    }

    public String getLabel() {
        return rowLabel + seatNumber;
    }
}
