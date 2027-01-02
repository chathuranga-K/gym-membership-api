package io.github.chathuranga_K.gym_membership_api.controller;

import io.github.chathuranga_K.gym_membership_api.model.FitnessClass;
import io.github.chathuranga_K.gym_membership_api.service.FitnessClassService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/fitness-classes")
public class FitnessClassController {
    private final FitnessClassService fitnessClassService;

    public FitnessClassController(FitnessClassService fitnessClassService) {
        this.fitnessClassService = fitnessClassService;
    }

    // Get all fitness classes
    @Operation(summary = "Get all fitness classes")
    @GetMapping
    public List<FitnessClass> getAllFitnessClasses() {
        return fitnessClassService.getAllFitnessClasses();
    }

    // Get a fitness class by given ID
    @Operation(summary = "Get a fitness class by class ID")
    @GetMapping("/{id}")
    public FitnessClass getFitnessClassById(@PathVariable Long id) {
        return fitnessClassService.getFitnessClassById(id);
    }
}
