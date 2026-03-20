package com.example.BusBookingSystem.repository;

import com.example.BusBookingSystem.entity.Booking;
import com.example.BusBookingSystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking,Integer>
{
    List<Booking> findByUser(User user);
}
