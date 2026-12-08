package com.example.midterm_cinema.service;

import com.example.midterm_cinema.model.*;import com.example.midterm_cinema.model.enums.*;import com.fasterxml.jackson.databind.JsonNode;import java.math.BigDecimal;import java.time.LocalDateTime;import java.util.*;

/** Maps REST response DTOs to the view models already used by the original FXML controllers. */
final class ApiModels {
 private ApiModels(){}
 static Movie movie(JsonNode n){return ApiClient.read(n,Movie.class);}
 static Room room(JsonNode n){return ApiClient.read(n,Room.class);}
 static Screening screening(JsonNode n){return ApiClient.read(n,Screening.class);}
 static Seat seat(JsonNode n){return ApiClient.read(n,Seat.class);}
 static User user(JsonNode n){UserRole role=UserRole.valueOf(n.path("role").asText("CUSTOMER"));return new User(n.path("id").asLong(),n.path("username").asText(),role);}
 static Booking booking(JsonNode n){String title=n.path("movieTitle").asText();Movie m=new Movie(title,"Details available in Encore.",1,"Cinema",null);Room r=new Room(n.path("room").asText());Screening s=new Screening(n.path("screeningId").asLong(),m,r,LocalDateTime.parse(n.path("startsAt").asText()),new BigDecimal("0.01"));return Booking.fromApi(n.path("id").asLong(),n.path("reference").asText(),null,s,LocalDateTime.parse(n.path("bookedAt").asText()),n.path("seatLabels").asText(),new BigDecimal(n.path("totalPrice").asText("0")));}
 static MovieStatistics statistics(JsonNode n){return new MovieStatistics(n.path("title").asText(),n.path("bookings").asLong(),n.path("tickets").asLong(),new BigDecimal(n.path("revenue").asText("0")));}
 static BookingSeat ticket(JsonNode n){String title=n.path("movieTitle").asText();Movie m=new Movie(title,"Ticket item",1,"Cinema",null);Room room=new Room(n.path("room").asText());LocalDateTime start=LocalDateTime.parse(n.path("startsAt").asText());Screening screening=new Screening(n.path("screeningId").asLong(),m,room,start,new BigDecimal("1.00"));String label=n.path("seatLabel").asText("A1");String row=label.replaceAll("[0-9]","");int number;try{number=Integer.parseInt(label.replaceAll("\\D", ""));}catch(Exception e){number=1;}Seat seat=new Seat(null,room,row,number,SeatType.NORMAL);User user=new User(n.path("userId").asLong(),n.path("username").asText(),UserRole.CUSTOMER);Booking booking=Booking.fromApi(0L,"",user,screening,start,label,new BigDecimal(n.path("price").asText("0")));return BookingSeat.fromApi(n.path("id").asLong(),booking,screening,seat,new BigDecimal(n.path("price").asText("0")));}
}
