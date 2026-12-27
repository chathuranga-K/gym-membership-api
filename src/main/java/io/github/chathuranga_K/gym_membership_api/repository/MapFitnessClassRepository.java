package io.github.chathuranga_K.gym_membership_api.repository;

import io.github.chathuranga_K.gym_membership_api.model.FitnessClass;
import io.github.chathuranga_K.gym_membership_api.model.Trainer;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class MapFitnessClassRepository implements FitnessClassRepository{
    private final Map<Long, FitnessClass> fitnessClasses = new HashMap<>();

    // Loads sample data for fitness classes
    public MapFitnessClassRepository() {
        save(new FitnessClass(1L, "Muay Thai", new Trainer(1L, "Suwan Peries"), 25, LocalDateTime.of(2026, 1, 11, 8, 30)));
        save(new FitnessClass(2L, "Yoga", new Trainer(2L, "Nuwan Dananjaya"), 20, LocalDateTime.of(2026,1,12,14,0)));
        save(new FitnessClass(3L, "Boxing", new Trainer(3L, "Kushan Saliyarathna"), 4, LocalDateTime.of(2027,1,16,13,20)));
        save(new FitnessClass(4L, "Zumba", new Trainer(4L, "Shanika Periyamulla"), 15, LocalDateTime.of(2027,1,13,10,30)));
        save(new FitnessClass(5L, "Kickbooxing", new Trainer(5L, "Gihan Wanigasuriya"), 10, LocalDateTime.of(2027,1,19,16,0)));
    }

    // save or update a fitness class
    @Override
    public void save(FitnessClass fitnessClass) {
        fitnessClasses.put(fitnessClass.getClassId(), fitnessClass);
    }

    // Return a fitness class by Id
    @Override
    public Optional<FitnessClass> findById(Long classId) {
        return Optional.ofNullable(fitnessClasses.get(classId));
    }

    // Return all fitness classes
    @Override
    public List<FitnessClass> findAll() {
        return fitnessClasses.values()
                .stream()
                .toList();
    }

    // Delete a fitness class by Id
    @Override
    public void deleteById(Long classId) {
        fitnessClasses.remove(classId);
    }



}
