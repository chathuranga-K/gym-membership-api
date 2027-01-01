package io.github.chathuranga_K.gym_membership_api.controller;

import io.github.chathuranga_K.gym_membership_api.model.ClassBooking;
import io.github.chathuranga_K.gym_membership_api.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("/bookings")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // Create a new booking for the member and the fitness class
    @PostMapping
    public ResponseEntity<ClassBooking> createBooking(@RequestParam Long memberId, @RequestParam Long classId) {
        ClassBooking booking = bookingService.createBooking(memberId, classId);
        return ResponseEntity.status(HttpStatus.CREATED).body(booking);
    }

    // Get all bookings for the member
    @GetMapping
    public List<ClassBooking> getBookingsByMemberId(@RequestParam Long memberId) {
        return bookingService.getAllBookingsByMember(memberId);
    }
}
