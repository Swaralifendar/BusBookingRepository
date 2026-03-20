package com.example.BusBookingSystem.config;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;


@Configuration
public class SecurityFilter
{
    @Autowired
    private CustomerUserDetailsService customerUserDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
//                                .requestMatchers("/**").permitAll()
                        .requestMatchers("/api/auth/**").permitAll()
//                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
//                        .requestMatchers("/api/bookings/**").hasRole("PASSENGER")
//
//                        .requestMatchers("/api/bus/add").hasRole("ADMIN")
//                                .requestMatchers("/api/bus/delete").hasRole("ADMIN")
//                                .requestMatchers("/api/bus/update").hasRole("ADMIN")
//                                .requestMatchers("/api/bus/all").hasAnyRole("ADMIN","PASSENGER")
//                                .requestMatchers("/api/bus/search").hasAnyRole("ADMIN","PASSENGER")
                        .anyRequest().authenticated()
                )
                .userDetailsService(customerUserDetailsService)

                .httpBasic(withDefaults())

                .exceptionHandling(ex -> ex

                        // Authentication Failed (401)
                        .authenticationEntryPoint((request, response, authException) -> {

                            String message = "Authentication Failed";

                            // Check if credentials missing
                            if (request.getHeader("Authorization") == null)
                            {
                                message = "No credentials provided";
                            }
                            else if(authException instanceof BadCredentialsException)
                            {
                                message = "Invalid username or password";
                            }
                            else if(authException instanceof UsernameNotFoundException)
                            {
                                message = "User not found";
                            }

                            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                            response.setContentType("application/json");
                            response.getWriter().write(
                                    "{ \"error\": \"Authentication Failed\", \"message\": \"" + message + "\" }"
                            );
                        })

                        // Authorization Error (403)
                        .accessDeniedHandler((request, response, ex2) -> {
                            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                            response.setContentType("application/json");
                            response.getWriter().write(
                                    "{ \"error\": \"Authorization Failed\", \"message\": \"Access denied\" }"
                            );
                        })
                );

        return http.build();
    }
}





//    @Bean
//    public InMemoryUserDetailsManager userDetailsService()
//    {
//
//        UserDetails passenger = User.withUserDetails(Passenger passenger)
//                .username(passenger.getUsername())
//                .password(passenger.getPassword())
//                .roles("PASSENGER")
//                .build();
//
//        UserDetails admin = User.withDefaultPasswordEncoder()
//                .username("admin")
//                .password("admin123")
//                .roles("ADMIN")
//                .build();
//
//        return new InMemoryUserDetailsManager(passenger, admin);
//
//    }
