package com.example.BusBookingSystem.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler
{
    @ExceptionHandler(ResourceNotFoundException.class)
    public Map<String, String> handleNotFound(ResourceNotFoundException ex)
    {
        Map<String, String> response = new HashMap<>();
        response.put("error", "Not Found");
        response.put("message", ex.getMessage());

        return response;
    }

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleRuntime(RuntimeException ex)
    {
        Map<String, String> response = new HashMap<>();
        response.put("error", "Bad Request");
        response.put("message", ex.getMessage());

        return response;
    }

    //  General runtime exception
//    @ExceptionHandler(RuntimeException.class)
//    @ResponseStatus(HttpStatus.BAD_REQUEST)
//    public Map<String, String> handleRuntime(RuntimeException ex) {
//
//        Map<String, String> response = new HashMap<>();
//        response.put("error", "Bad Request");
//        response.put("message", ex.getMessage());
//
//        return response;
//    }
//
//    @ExceptionHandler(ResourceNotFoundException.class)
//    public Map<String, String> handleNotFound(ResourceNotFoundException ex) {
//
//        Map<String, String> response = new HashMap<>();
//        response.put("error", "Not Found");
//        response.put("message", ex.getMessage());
//
//        return response;
//    }
//
//    // General runtime exception
//    @ExceptionHandler(RuntimeException.class)
//    @ResponseStatus(HttpStatus.BAD_REQUEST)
//    public Map<String, String> handleRuntime(RuntimeException ex) {
//
//        Map<String, String> response = new HashMap<>();
//        response.put("error", "Bad Request");
//        response.put("message", ex.getMessage());
//
//        return response;
//    }
}
