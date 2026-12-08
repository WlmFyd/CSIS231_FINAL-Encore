package com.example.midterm_cinema.model;

public class Room {
    private Long id;

    private String name;

    public Room() {}

    public Room(String name) {
        this.name = name;
    }

    public Room(Long id,String name){this.id=id;this.name=name;}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
