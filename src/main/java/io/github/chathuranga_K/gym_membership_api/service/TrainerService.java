package io.github.chathuranga_K.gym_membership_api.service;

import io.github.chathuranga_K.gym_membership_api.exception.NotFoundException;
import io.github.chathuranga_K.gym_membership_api.model.Trainer;
import io.github.chathuranga_K.gym_membership_api.repository.TrainerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TrainerService {
    private final TrainerRepository trainerRepository;

    public TrainerService(TrainerRepository trainerRepository) {
        this.trainerRepository = trainerRepository;
    }

    // Get all trainers
    public List<Trainer> getAllTrainers() {
        return trainerRepository.findAll();
    }

    // Get a trainer by given ID
    public Trainer getTrainerById(Long trainerId) {
        Optional<Trainer> trainerOptional = trainerRepository.findById(trainerId);

        // Check if the trainer exists, if not throw NotFoundException
        if (trainerOptional.isEmpty()) {
            throw new NotFoundException("Trainer", trainerId);
        }
        return trainerOptional.get();
    }
}
