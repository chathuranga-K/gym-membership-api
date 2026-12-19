package io.github.chathuranga_K.gym_membership_api.model;

public class Trainer {
    private long trainerID;
    private String trainerName;

    // default constructor
    public Trainer() {}

    // Parameterized constructor
    public Trainer(long trainerID, String trainerName) {
        this.trainerID = trainerID;
        this.trainerName = trainerName;
    }

    // TrainerID
    public long getTrainerID() {
        return trainerID;}
    public void setTrainerID(long trainerID) {
        this.trainerID = trainerID;}

    // TrainerName
    public String getTrainerName() {
        return trainerName;}
    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;}
}