package com.tresbe_redsis.back.handler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.tresbe_redsis.back.exceptions.PayNotFoundExceptions;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(PayNotFoundExceptions.class)
    public ResponseEntity<Map<String, Object>> handleEntidadNoEncontrada(PayNotFoundExceptions ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("status", HttpStatus.NOT_FOUND.value());
        error.put("message", ex.getMessage());
        error.put("timestamp", LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

}
