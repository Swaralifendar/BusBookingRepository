package com.example.BusBookingSystem.service;

import com.example.BusBookingSystem.entity.Passenger;
import com.example.BusBookingSystem.exception.ResourceNotFoundException;
import com.example.BusBookingSystem.repository.PassengerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PassengerService
{
    @Autowired
    private PassengerRepository passengerRepository;

    //  Get all passengers
    public List<Passenger> getAllPassengers() {
        return passengerRepository.findAll();
    }

    // Get passenger by ID
    public Passenger getPassengerById(int id) {
        return passengerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Passenger not found"));
    }

    //  Delete passenger
    public String deletePassenger(int id) {

        Passenger passenger = passengerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Passenger not found"));

        passengerRepository.delete(passenger);
        return "Passenger deleted successfully";
    }
}
