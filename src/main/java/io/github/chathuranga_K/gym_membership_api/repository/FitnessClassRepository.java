package io.github.chathuranga_K.gym_membership_api.repository;

import io.github.chathuranga_K.gym_membership_api.model.FitnessClass;

import java.util.List;
import java.util.Optional;

public interface FitnessClassRepository {

    // Save a new fitness class or update
    void save(FitnessClass fitnessClass);

    // Return a fitness class by Id
    Optional<FitnessClass> findById(Long classId);

    // Return all fitness classes
    List<FitnessClass> findAll();

    // Delete a fitness class by Id
    void deleteById(Long classId);
}
