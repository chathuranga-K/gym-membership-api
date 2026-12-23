package io.github.chathuranga_K.gym_membership_api.repository;

import io.github.chathuranga_K.gym_membership_api.model.FitnessClass;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class MapFitnessClassRepository implements FitnessClassRepository{
    private final Map<Long, FitnessClass> fitnessClasses = new HashMap<>();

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
