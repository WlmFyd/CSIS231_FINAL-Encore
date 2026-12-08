package com.example.midterm_cinema.backend;

import com.example.midterm_cinema.backend.service.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BackendServices {
    @Bean AdminService adminService(){return new AdminService();}
    @Bean AuthService authService(){return new AuthService();}
    @Bean BookingService bookingService(){return new BookingService();}
    @Bean CinemaService cinemaService(){return new CinemaService();}
    @Bean DemoDataService demoDataService(){return new DemoDataService();}
}


