package com.example.BusBookingSystem.service;

import com.example.BusBookingSystem.entity.Bus;
import com.example.BusBookingSystem.exception.ResourceNotFoundException;
import com.example.BusBookingSystem.repository.BusRepository;
import com.example.BusBookingSystem.repository.PassengerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class BusService
{
    @Autowired
    private BusRepository busRepository;

    public Bus addBus(Bus bus)
    {
        bus.setAvailableSeats(bus.getTotalSeats());
        return busRepository.save(bus);
    }

    public List<Bus> getAllBuses()
    {
        return busRepository.findAll();
    }

    public List<Bus> searchBus(String source, String destination)
    {
        return busRepository.findBySourceAndDestination(source,destination);
    }

    public Bus updateBus(int id, Bus updateBus)
    {
        Bus bus = busRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bus not found"));

        bus.setName(updateBus.getName());
        bus.setNumber(updateBus.getNumber());
        bus.setSource(updateBus.getSource());
        bus.setDestination(updateBus.getDestination());
        bus.setFare(updateBus.getFare());

        return busRepository.save(bus);
    }

    public String deleteBus(int id)
    {
        Bus bus = busRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bus not found"));
        busRepository.delete(bus);
        return "Bus deleted successfully";
    }

    public int getRemainingSeats(int id)
    {
        Bus bus = busRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bus not found"));

        return bus.getAvailableSeats();
    }


}
