package io.github.chathuranga_K.gym_membership_api.repository;

import io.github.chathuranga_K.gym_membership_api.model.*;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class MapClassBookingRepository implements ClassBookingRepository{
    private final Map<Long, ClassBooking> classBookings = new HashMap<>();

    // Loads sample data for class bookings
    public MapClassBookingRepository() {
        save(new ClassBooking((1L), new Member(1001L, "Withange Diyaguarachchi", "withange.info@gmail.com", new BasicMembership(101L, "Basic")),new FitnessClass(1L, "Muay Thai", new Trainer(1L, "Suwan Peries"), 25, LocalDateTime.of(2026, 1, 11, 8, 30)), LocalDateTime.of(2027, 1, 5, 8, 0)));
        save(new ClassBooking((2L), new Member(1002L, "Vihanga Perera", "vihanga.perera@gmail.com", new BasicMembership(102L, "Basic")), new FitnessClass(2L, "Yoga", new Trainer(2L, "Nuwan Dananjaya"), 20, LocalDateTime.of(2026,1,12,14,0)), LocalDateTime.of(2027, 12, 31, 8, 0)));
        save(new ClassBooking((3L), new Member(1003L, "Nuwan Perera", "Nuwan.perera@gmail.com", new StudentMembership(103L, "Student")), new FitnessClass(3L, "Boxing", new Trainer(3L, "Kushan Saliyarathna"), 4, LocalDateTime.of(2027,1,16,13,20)), LocalDateTime.of(2027, 1, 7, 8, 0)));
        save(new ClassBooking((4L), new Member(1004L, "Kasun Navod", "kasun.navod@gmail.com", new StudentMembership(104L, "Student")),new FitnessClass(4L, "Zumba", new Trainer(4L, "Shanika Periyamulla"), 15, LocalDateTime.of(2027,1,13,10,30)), LocalDateTime.of(2026, 12, 31, 8, 0)));
        save(new ClassBooking((5L), new Member(1005L, "Natasha Thanugi", "natasha.thanugi@gmail.com", new PremiumMembership(105L, "Premium")), new FitnessClass(5L, "Kickbooxing", new Trainer(5L, "Gihan Wanigasuriya"), 10, LocalDateTime.of(2027,1,19,16,0)), LocalDateTime.of(2027, 1, 11, 8, 0)));
    }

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
