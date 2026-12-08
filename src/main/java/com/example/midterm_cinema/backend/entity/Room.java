package com.example.midterm_cinema.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "rooms")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 80)
    private String name;

    protected Room() {}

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



