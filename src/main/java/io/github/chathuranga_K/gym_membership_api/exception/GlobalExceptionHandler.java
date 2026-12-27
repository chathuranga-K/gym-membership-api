package io.github.chathuranga_K.gym_membership_api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    // Handles NotFoundException and returns a 404 response
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFoundException(NotFoundException exception) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("message", exception.getMessage()));
    }

    // Handles BookingRuleException and returns a 409 response
    @ExceptionHandler(BookingRuleException.class)
    public ResponseEntity<Map <String, String>> handleBookingRuleException(BookingRuleException exception) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("message", exception.getMessage()));
    }

    // Handles IllegalArgumentException and returns a 400 response
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map <String, String>> handleInvalidInputException(IllegalArgumentException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("message", exception.getMessage()));
    }
}
