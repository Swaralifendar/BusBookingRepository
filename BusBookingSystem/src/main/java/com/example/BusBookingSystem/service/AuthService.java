package com.example.BusBookingSystem.service;

import com.example.BusBookingSystem.entity.User;
import com.example.BusBookingSystem.exception.ResourceNotFoundException;
import com.example.BusBookingSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService
{
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // 1. To register the User
    public User register(User user)
    {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("PASSENGER");
        return userRepository.save(user);
    }

    // 2. To Login and validation of user
//    public User login(String username, String password)
//    {
//        if (username.equals("admin") && password.equals("admin123")) {
//            User admin = new User();
//            admin.setUsername("admin");
//            admin.setRole("ADMIN");
//            return admin;
//        }
//
//        User user = userRepository.findByUsername(username)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
//
//        if(!passwordEncoder.matches(password,user.getPassword()))
//        {
//            throw new RuntimeException("Invalid Password");
//        }
//        return user;
//    }

}
