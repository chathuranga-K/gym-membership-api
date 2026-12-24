package io.github.chathuranga_K.gym_membership_api.service;

import io.github.chathuranga_K.gym_membership_api.repository.ClassBookingRepository;
import io.github.chathuranga_K.gym_membership_api.repository.FitnessClassRepository;
import io.github.chathuranga_K.gym_membership_api.repository.MemberRepository;
import io.github.chathuranga_K.gym_membership_api.repository.TrainerRepository;
import org.springframework.stereotype.Service;

@Service
public class BookingService {
    private final MemberRepository memberRepository;
    private final TrainerRepository trainerRepository;
    private final FitnessClassRepository fitnessClassRepository;
    private final ClassBookingRepository classBookingRepository;

    public BookingService(MemberRepository memberRepository, TrainerRepository trainerRepository, FitnessClassRepository fitnessClassRepository, ClassBookingRepository classBookingRepository) {
        this.memberRepository = memberRepository;
        this.trainerRepository = trainerRepository;
        this.fitnessClassRepository = fitnessClassRepository;
        this.classBookingRepository = classBookingRepository;
    }
}
