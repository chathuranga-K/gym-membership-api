package io.github.chathuranga_K.gym_membership_api.model;

public class Trainer {
    private long trainerId;
    private String trainerName;

    // default constructor
    public Trainer() {}

    // Parameterized constructor
    public Trainer(long trainerId, String trainerName) {
        this.trainerId = trainerId;
        this.trainerName = trainerName;
    }

    // TrainerId
    public long getTrainerId() {
        return trainerId;}
    public void setTrainerId(long trainerId) {
        this.trainerId = trainerId;}

    // TrainerName
    public String getTrainerName() {
        return trainerName;}
    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;}
}