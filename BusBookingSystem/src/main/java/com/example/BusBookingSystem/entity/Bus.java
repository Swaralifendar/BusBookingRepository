package com.example.BusBookingSystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Bus
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String number;
    private String source;
    private String destination;
    private int totalSeats ;
    private int availableSeats;
    private int fare;

    @OneToMany(mappedBy = "bus")
    private List<Booking> booking;
}
