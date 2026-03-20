package com.example.BusBookingSystem.config;

import com.example.BusBookingSystem.entity.User;
import com.example.BusBookingSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomerUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        // HARDCODED ADMIN
        if (username.equals("admin")) {
            System.out.println("Admin login hit"); // debug

            return org.springframework.security.core.userdetails.User
                    .withUsername("admin")
                    .password("{noop}admin123")
                    .roles("ADMIN")
                    .build();
        }

        // Passengers - Users
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole())
                        .build();
    }

}


//
//@Override
//public org.springframework.security.core.userdetails.UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
//{
//    // Admin
//    if(username.equals("admin"))
//    {
//        return org.springframework.security.core.userdetails.User
//                .withUsername("admin")
//                .password("{noop}admin123")
//                .roles("ADMIN")
//                .build();
//    }