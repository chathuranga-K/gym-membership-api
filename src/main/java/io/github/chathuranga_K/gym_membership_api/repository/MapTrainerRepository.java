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

    // Loads sample data for trainers
    public MapTrainerRepository() {
        save(new Trainer(1L, "Suwan Peries"));
        save(new Trainer(2L, "Nuwan Dananjaya"));
        save(new Trainer(3L, "Kushan Saliyarathna"));
        save(new Trainer(4L, "Shanika Periyamulla"));
        save(new Trainer(5L, "Gihan Wanigasuriya"));
    }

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
