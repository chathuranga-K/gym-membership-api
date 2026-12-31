package io.github.chathuranga_K.gym_membership_api.service;

import io.github.chathuranga_K.gym_membership_api.exception.BookingRuleException;
import io.github.chathuranga_K.gym_membership_api.exception.NotFoundException;
import io.github.chathuranga_K.gym_membership_api.model.ClassBooking;
import io.github.chathuranga_K.gym_membership_api.model.FitnessClass;
import io.github.chathuranga_K.gym_membership_api.model.Member;
import io.github.chathuranga_K.gym_membership_api.repository.ClassBookingRepository;
import io.github.chathuranga_K.gym_membership_api.repository.FitnessClassRepository;
import io.github.chathuranga_K.gym_membership_api.repository.MemberRepository;
import io.github.chathuranga_K.gym_membership_api.repository.TrainerRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    private final MemberRepository memberRepository;
    private final TrainerRepository trainerRepository;
    private final FitnessClassRepository fitnessClassRepository;
    private final ClassBookingRepository classBookingRepository;
    private Long nextBookingId = 6L;

    public BookingService(MemberRepository memberRepository, TrainerRepository trainerRepository, FitnessClassRepository fitnessClassRepository, ClassBookingRepository classBookingRepository) {
        this.memberRepository = memberRepository;
        this.trainerRepository = trainerRepository;
        this.fitnessClassRepository = fitnessClassRepository;
        this.classBookingRepository = classBookingRepository;
    }

    // Create a new booking for a member and a fitness class
    public void createBooking(Long memberId, Long classId) {
        Optional<Member> memberOptional = memberRepository.findById(memberId);
        Optional<FitnessClass> fitnessClassOptional = fitnessClassRepository.findById(classId);
        List<ClassBooking> memberBookings = classBookingRepository.findByMemberId(memberId);


        // Check if the member is exist
        if (memberOptional.isEmpty()) {
            throw new NotFoundException("Member", memberId);
        }

        // Check if the fitness class is exist
        if (fitnessClassOptional.isEmpty()) {
            throw new NotFoundException("FitnessClass", classId);
        }

        // Find the number of bookings for the given class Id
        long bookedCount = classBookingRepository.findAll().stream()
                .filter(classBooking -> classBooking.getFitnessClass().getClassId().equals(classId))        // Filter bookings for the given class Id
                .count();

        // Check if the class is already booked by the member
        if (bookedCount >= fitnessClassOptional.get().getCapacity()) {
            throw new BookingRuleException("Fitness class ");
        }

        // Find if the member has already booked for the given class Id
        boolean alreadyBooked = memberBookings.stream()
                .anyMatch(classBooking -> classBooking.getFitnessClass().getClassId().equals(classId));

        // Check if the member has already booked classes
        if (alreadyBooked) {
            throw new BookingRuleException("Member has already booked this class. Cannot create a another booking.");
        }
    }
}
