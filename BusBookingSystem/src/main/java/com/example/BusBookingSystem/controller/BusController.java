package com.example.BusBookingSystem.controller;

import com.example.BusBookingSystem.entity.Bus;
import com.example.BusBookingSystem.service.BusService;
import org.hibernate.property.access.spi.BuiltInPropertyAccessStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bus")
public class BusController
{
    @Autowired
    private BusService busService;

    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String addBus(@RequestBody Bus bus)
    {
        busService.addBus(bus);
        return "Bus added successfully";
    }
    // Post ->  http://localhost:8080/api/bus/add
    // in body - json
    // {
    //    "name" : "Purple",
    //    "number" : "B1",
    //    "source" : "Nagpur",
    //    "destination" : "Pune",
    //    "totalSeats" : 40,
    //    // "availableSeats" : 40,
    //    "fare" : 250
    //}
    // in basic auth - add admin credentials

    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('ADMIN','PASSENGER')")
    public List<Bus> getAllBuses()
    {
        return busService.getAllBuses();
    }
    // Get ->  http://localhost:8080/api/bus/all
    // In Basic auth - credentials

    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN','PASSENGER')")
    public List<Bus> searchBus(@RequestBody Map<String,String> request)
    {
        String source = request.get("source");
        String destination = request.get("destination");
        return busService.searchBus(source,destination);
    }
    // Post ->  http://localhost:8080/api/bus/search
    // Body - Json
    // {
    //  "source": "Nagpur",
    //  "destination": "Mumbai"
    //}
    // basic auth -> credentials

    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Bus updateBus(@PathVariable int id, @RequestBody Bus bus)
    {
        return busService.updateBus(id,bus);
    }
    // Put ->  http://localhost:8080/api/bus/update/1
    // Body - json
    //{
    //       "name" : "Purple",
    //       "number" : "B1",
    //       "source" : "Nagpur",
    //       "destination" : "Pune",
    //       "totalSeats" : 40,
    //       "fare" : 260
    //    }
    // Basic auth -> credentials of admin


    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteBus(@PathVariable int id)
    {
        return busService.deleteBus(id);
    }
    // Delete ->  http://localhost:8080/api/bus/delete/2
    // Basic Auth -> credentials of admin


    @GetMapping("/{id}/seats")
    @PreAuthorize("hasAnyRole('ADMIN','PASSENGER')")
    public Map<String, Integer> getRemainingSeats(@PathVariable int id)
    {
        int seats = busService.getRemainingSeats(id);

        Map<String, Integer> response = new HashMap<>();
        response.put("remainingSeats", seats);

        return response;
    }

}
