package com.example.BusBookingSystem.controller;

import com.example.BusBookingSystem.entity.User;
import com.example.BusBookingSystem.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController
{
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public User register(@RequestBody User user)
    {
        return authService.register(user);
    }
    // Post -> http://localhost:8080/api/auth/register
    // {
    //    "username" : "user2",   || "user3"
    //    "password": "user234"   || "user345
    //}

    //{
    //    "username" : "user4",
    //    "password": "user456"
    //}

//    @PostMapping("/login")
//    public User login(@RequestBody User user)
//    {
//        return authService.login(user.getUsername(), user.getPassword());
//    }


    @PostMapping("/login")
    public Map<String, String> login() {

        Map<String, String> response = new HashMap<>();
        response.put("message", "Login successful");

        return response;
    }
    // Passenger Login
    // Post ->  http://localhost:8080/api/auth/login
    // {
    //    "username" : "user1",
    //    "password": "user123"
    //}

    // Admin Login
    // Post -> http://localhost:8080/api/auth/login
    //{
    //    "username" : "admin",
    //    "password": "admin123"
    //}


}
