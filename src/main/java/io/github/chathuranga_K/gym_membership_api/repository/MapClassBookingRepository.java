package io.github.chathuranga_K.gym_membership_api.repository;

import io.github.chathuranga_K.gym_membership_api.model.ClassBooking;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class MapClassBookingRepository implements ClassBookingRepository{
    private final Map<Long, ClassBooking> classBookings = new HashMap<>();

    // Save or update a class booking
    @Override
    public void save(ClassBooking classBooking) {
        classBookings.put(classBooking.getBookingId(), classBooking);
    }

    // Return a class booking by Id
    @Override
    public Optional<ClassBooking> findById(Long bookingId) {
        return Optional.ofNullable(classBookings.get(bookingId));
    }

    // Return all class bookings
    @Override
    public List<ClassBooking> findAll() {
        return classBookings.values()
                .stream()
                .toList();
    }

    // Delete a class booking by Id
    @Override
    public void deleteById(Long bookingId) {
        classBookings.remove(bookingId);
    }

    // Return all class bookings by member Id
    @Override
    public List<ClassBooking> findByMemberId(Long memberId) {
        return classBookings.values()
                .stream()
                .filter(classBooking -> classBooking.getMember().getMemberId().equals(memberId))
                .toList();
    }
}
