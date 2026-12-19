package io.github.chathuranga_K.gym_membership_api.model;

// store date and time informations
import java.time.LocalDateTime;

public class FitnessClass {
    private long classID;
    private String name;
    private Trainer trainer;
    private int capacity;
    private LocalDateTime startTime;

    // default constructor
    public FitnessClass() {}

    // Parameterized constructor
    public FitnessClass(long classID, String name, Trainer trainer, int capacity, LocalDateTime startTime) {
        this.classID = classID;
        this.name = name;
        this.trainer = trainer;
        this.capacity = capacity;
        this.startTime = startTime;
    }

    // ClassID
    public long getClassID() {
        return classID;}
    public void setClassID(long classID) {
        this.classID = classID;}

    // Name
    public String getName() {
        return name;}
    public void setName(String name) {
        this.name = name;}

    // Trainer
    public Trainer getTrainer() {
        return trainer;}
    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;}

    // Capacity
    public int getCapacity() {
        return capacity;}
    public void setCapacity(int capacity) {
        this.capacity = capacity;}

    // StartTime
    public LocalDateTime getStartTime() {
        return startTime;}
    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;}
}
