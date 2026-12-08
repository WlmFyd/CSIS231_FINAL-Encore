package com.example.final_cinema.backend;

import com.example.final_cinema.backend.service.DemoDataService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CinemaServer {
    public static void main(String[] args) { SpringApplication.run(CinemaServer.class, args); }
    @Bean CommandLineRunner seedCinema(DemoDataService data) { return args -> data.initialize(); }
}


