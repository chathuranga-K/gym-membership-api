package io.github.chathuranga_K.gym_membership_api.repository;

import io.github.chathuranga_K.gym_membership_api.model.Trainer;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class MapTrainerRepository implements TrainerRepository{
    private final Map<Long, Trainer> trainers = new HashMap<>();

    // Save or update a trainer
    @Override
    public void save(Trainer trainer) {
        trainers.put(trainer.getTrainerId(), trainer);
    }

    // Return a trainer by Id
    @Override
    public Optional<Trainer> findById(Long Id) {
        return Optional.ofNullable(trainers.get(Id));
    }

    // Return all trainers
    @Override
    public List<Trainer> findAll() {
        return trainers.values()
                .stream()
                .toList();
    }

    // Delete a trainer by Id
    @Override
    public void deleteById(Long Id) {
        trainers.remove(Id);
    }
}
