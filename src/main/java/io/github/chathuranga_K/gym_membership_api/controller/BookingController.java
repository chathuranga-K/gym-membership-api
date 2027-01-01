package io.github.chathuranga_K.gym_membership_api.controller;

import io.github.chathuranga_K.gym_membership_api.model.ClassBooking;
import io.github.chathuranga_K.gym_membership_api.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController("/bookings")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // Create a new booking for a member and a fitness class
    @PostMapping
    public ResponseEntity<ClassBooking> createBooking(@RequestParam Long memberId, @RequestParam Long classId) {
        ClassBooking booking = bookingService.createBooking(memberId, classId);
        return ResponseEntity.status(HttpStatus.CREATED).body(booking);
    }
}
