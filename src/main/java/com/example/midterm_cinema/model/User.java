package com.example.midterm_cinema.model;

import com.example.midterm_cinema.model.enums.UserRole;

public class User {
    private Long id;

    private String username;

    private UserRole role;

    public User() {}

    public User(String username, UserRole role) {
        this.username = username;
        this.role = role;
    }

    public User(Long id,String username,UserRole role){this(username,role);this.id=id;}

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public UserRole getRole() {
        return role;
    }

}
