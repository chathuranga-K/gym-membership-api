package io.github.chathuranga_K.gym_membership_api.repository;

import io.github.chathuranga_K.gym_membership_api.model.ClassBooking;
import io.github.chathuranga_K.gym_membership_api.model.FitnessClass;
import io.github.chathuranga_K.gym_membership_api.model.Trainer;

import java.util.List;
import java.util.Optional;

public interface ClassBookingRepository {

    // Save a new class booking or update an existing one
    void save(ClassBooking classBooking);

    // Return a trainer by Id
    Optional<ClassBooking> findById(Long bookingId);

    // Return all fitness classes
    List<ClassBooking> findAll();

    // Delete a class booking by Id
    void deleteById(Long bookingId);

    // Return all class bookings by member Id
    List<ClassBooking> findByMemberId(Long memberId);
}
