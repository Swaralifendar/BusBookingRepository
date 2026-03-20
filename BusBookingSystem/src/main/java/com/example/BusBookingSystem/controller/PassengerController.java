package com.example.BusBookingSystem.controller;

import com.example.BusBookingSystem.entity.Passenger;
import com.example.BusBookingSystem.service.PassengerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/passengers")
public class PassengerController
{
    @Autowired
    private PassengerService passengerService;

    //  View all passengers (ADMIN only)
    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Passenger> getAllPassengers() {
        return passengerService.getAllPassengers();
    }
    // Get -> http://localhost:8080/api/passengers/all
    // basic auth -> Admin credentials

    //  Get passenger by ID
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Passenger getPassenger(@PathVariable int id) {
        return passengerService.getPassengerById(id);
    }
    // Get -> http://localhost:8080/api/passengers/1
    // Basic auth -> Admin credentials

    // Delete passenger (ADMIN only)
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deletePassenger(@PathVariable int id) {
        return passengerService.deletePassenger(id);
    }
}
