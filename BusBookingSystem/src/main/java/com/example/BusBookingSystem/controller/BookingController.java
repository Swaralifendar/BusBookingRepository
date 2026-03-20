package com.example.BusBookingSystem.controller;

import com.example.BusBookingSystem.entity.Booking;
import com.example.BusBookingSystem.entity.Passenger;
import com.example.BusBookingSystem.repository.BusRepository;
import com.example.BusBookingSystem.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    @Autowired
    private BookingService bookingService;

    @PostMapping("/book")
    @PreAuthorize("hasAnyRole('ADMIN','PASSENGER')")
    public Booking bookTicket(
            @RequestParam int bus_id,
            @RequestParam int seats,
            @RequestBody Passenger passenger) {
        return bookingService.bookTicket(bus_id, seats, passenger);
    }

    // Post -> http://localhost:8080/api/bookings/book?bus_id=2&seats=3
    // {
    //    "name": "Swarali",
    //  "phone": "1234567891"
    //}
    // base auth -> credentials
    // POST /api/bookings/book?busId=2&seats=3

    @GetMapping("/my-bookings")
    @PreAuthorize("hasAnyRole('ADMIN','PASSENGER')")
    public List<Booking> getMyBookings() {
        return bookingService.getUserBookings();
    }
    // Get -> http://localhost:8080/api/bookings/my-bookings
    // base auth -> credentials

    @DeleteMapping("/cancel/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PASSENGER')")
    public String cancelBooking(@PathVariable int id) {
        return bookingService.cancelBooking(id);
    }
    // Delete -> /api/bookings/cancel/1

    @PutMapping("/update/{id}/{seatsToCancel}")
    @PreAuthorize("hasAnyRole('ADMIN','PASSENGER')")
    public Booking updateBooking(@PathVariable int id, @PathVariable int seatsToCancel) {
        return bookingService.updateBookingSeats(id, seatsToCancel);
    }
    // Put ->  http://localhost:8080/api/bookings/update/2/2
    // Base Auth -> credentials

}













//    public int getRemainingSeats(int id)
//    {
//        Bus bus = busRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Bus not found"));
//
//        return bus.getAvailableSeats();
//    }


//    @PostMapping("/book")
//    @PreAuthorize("hasAnyRole('ADMIN','PASSENGER')")
//    public Booking bookTicket(@RequestParam int bus_id,
//                              @RequestBody Passenger passenger) {
//
//        return bookingService.bookTicket(bus_id, passenger);
//    }