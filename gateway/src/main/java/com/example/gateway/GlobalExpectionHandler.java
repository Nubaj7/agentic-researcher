package com.example.gateway;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExpectionHandler {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> onAny (Exception e)
    {
        return ResponseEntity.status(502).body("Upstream error: " + e.getMessage());

    }
}
