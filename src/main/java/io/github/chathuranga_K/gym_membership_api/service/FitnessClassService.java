package io.github.chathuranga_K.gym_membership_api.service;

import io.github.chathuranga_K.gym_membership_api.exception.NotFoundException;
import io.github.chathuranga_K.gym_membership_api.model.FitnessClass;
import io.github.chathuranga_K.gym_membership_api.repository.FitnessClassRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FitnessClassService {
    private final FitnessClassRepository fitnessClassRepository;

    public FitnessClassService (FitnessClassRepository fitnessClassRepository) {
        this.fitnessClassRepository = fitnessClassRepository;
    }

    // Get all fitness classes
    public List<FitnessClass> getAllFitnessClasses() {
        return fitnessClassRepository.findAll();
    }

    // Get a fitness class by given ID
    public FitnessClass getFitnessClassById(Long classId) {
        Optional<FitnessClass> fitnessClassOptional = fitnessClassRepository.findById(classId);

        // Check if the fitness class exists, if not throw NotFoundException
        if (fitnessClassOptional.isEmpty()) {
            throw new NotFoundException("Fitness Class", classId);
        }
        return fitnessClassOptional.get();
    }
}