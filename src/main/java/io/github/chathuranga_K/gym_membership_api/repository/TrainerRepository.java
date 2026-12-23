package io.github.chathuranga_K.gym_membership_api.repository;

import io.github.chathuranga_K.gym_membership_api.model.Trainer;

import java.util.List;
import java.util.Optional;

public interface TrainerRepository {

    // Save a new trainer or update an existing trainer
    void save(Trainer trainer);

    // Return a trainer by given Id
    Optional<Trainer> findById(Long Id);

    // Return all trainers
    List<Trainer> findAll();

    // Deletes a trainer by given Id
    void deleteById(Long Id);
}
