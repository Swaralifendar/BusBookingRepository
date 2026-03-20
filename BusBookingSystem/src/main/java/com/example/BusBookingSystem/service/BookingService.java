package com.example.BusBookingSystem.service;

import com.example.BusBookingSystem.entity.Booking;
import com.example.BusBookingSystem.entity.Bus;
import com.example.BusBookingSystem.entity.Passenger;
import com.example.BusBookingSystem.entity.User;
import com.example.BusBookingSystem.exception.ResourceNotFoundException;
import com.example.BusBookingSystem.repository.BookingRepository;
import com.example.BusBookingSystem.repository.BusRepository;
import com.example.BusBookingSystem.repository.PassengerRepository;
import com.example.BusBookingSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService
{
    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private BusRepository busRepository;

    @Autowired
    private PassengerRepository passengerRepository;

    @Autowired
    private UserRepository userRepository;

    public Booking bookTicket(int bus_id, int seats, Passenger passenger)
   {
     String username = SecurityContextHolder.getContext()
            .getAuthentication()
            .getName();

     User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

     Bus bus = busRepository.findById(bus_id)
            .orElseThrow(() -> new ResourceNotFoundException("Bus Not Found"));

     //  CHECK MULTIPLE SEATS
     if (bus.getAvailableSeats() < seats)
     {
        throw new RuntimeException("Not enough seats available");
     }

     // REDUCE MULTIPLE SEATS
     bus.setAvailableSeats(bus.getAvailableSeats() - seats);
     busRepository.save(bus);

     Passenger savedPassenger = passengerRepository.save(passenger);

     Booking booking = new Booking();
     booking.setBus(bus);
     booking.setPassenger(savedPassenger);
     booking.setUser(user);
     booking.setNumberOfSeats(seats);

     return bookingRepository.save(booking);
   }

    public List<Booking> getUserBookings()
    {
        // get logged-in username
        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        //  fetch user
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        //  return bookings
        return bookingRepository.findByUser(user);
    }

    public String cancelBooking(int bookingId)
    {
        // get logged-in user
        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        //  get booking
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        //  check ownership
        if (booking.getUser().getId() != user.getId()) {
            throw new RuntimeException("You cannot cancel this booking");
        }

        //  increase seats
        Bus bus = booking.getBus();
        bus.setAvailableSeats(bus.getAvailableSeats() + 1);
        busRepository.save(bus);

        //  delete booking
        bookingRepository.delete(booking);

        return "Booking cancelled successfully";
    }

    public Booking updateBookingSeats(int bookingId, int seatsToCancel)
    {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        int currentSeats = booking.getNumberOfSeats();

        if(seatsToCancel <= 0 || seatsToCancel > currentSeats)
        {
            throw new RuntimeException("Invalid number of seats to cancel");
        }

        int updateSeats = currentSeats - seatsToCancel;
        booking.setNumberOfSeats(updateSeats);

        Bus bus = booking.getBus();
        bus.setAvailableSeats(bus.getAvailableSeats() + seatsToCancel);
        busRepository.save(bus);

        return bookingRepository.save(booking);
    }

}




// public Booking bookTicket(int bus_id, int seats, Passenger passenger)
//{
//    String username = SecurityContextHolder.getContext()
//            .getAuthentication()
//            .getName();
//
//    User user = userRepository.findByUsername(username)
//            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
//
//    Bus bus = busRepository.findById(bus_id)
//            .orElseThrow(() -> new ResourceNotFoundException("Bus Not Found"));
//
//    //  CHECK MULTIPLE SEATS
//    if (bus.getAvailableSeats() < seats)
//    {
//        throw new RuntimeException("Not enough seats available");
//    }
//
//    // REDUCE MULTIPLE SEATS
//    bus.setAvailableSeats(bus.getAvailableSeats() - seats);
//    busRepository.save(bus);
//
//    Passenger savedPassenger = passengerRepository.save(passenger);
//
//    Booking booking = new Booking();
//    booking.setBus(bus);
//    booking.setPassenger(savedPassenger);
//    booking.setUser(user);
//    booking.setNumberOfSeats(seats); // NEW
//
//    return bookingRepository.save(booking);
//}

//    public int getBookedSeats(int bookingId)
//    {
//        Booking booking = bookingRepository.findById(bookingId)
//                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
//
//        return booking.getNumberOfSeats();
//    }




//    public String cancelBookingBySeats(int id, int seatsToCancel)
//    {
//        String username = SecurityContextHolder.getContext()
//                .getAuthentication()
//                .getName();
//
//        User user = userRepository.findByUsername(username)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
//
//        //  get booking
//        Booking booking = bookingRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
//
//        //  check ownership
//        if (booking.getUser().getId() != user.getId()) {
//            throw new RuntimeException("You cannot cancel this booking");
//        }
//
//        Bus bus = booking.getBus();
//        bus.setAvailableSeats(bus.getAvailableSeats() + seats);
//        busRepository.save(bus);
//
//        //  delete booking
//        bookingRepository.delete(booking);
//
//        return "Booking cancelled successfully";
//    }
