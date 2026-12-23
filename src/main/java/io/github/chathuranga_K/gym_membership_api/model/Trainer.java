package io.github.chathuranga_K.gym_membership_api.model;

public class Trainer {
    private Long trainerId;
    private String trainerName;

    // default constructor
    public Trainer() {}

    // Parameterized constructor
    public Trainer(Long trainerId, String trainerName) {
        this.trainerId = trainerId;
        this.trainerName = trainerName;
    }

    // TrainerId
    public Long getTrainerId() {
        return trainerId;}
    public void setTrainerId(Long trainerId) {
        this.trainerId = trainerId;}

    // TrainerName
    public String getTrainerName() {
        return trainerName;}
    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;}
}