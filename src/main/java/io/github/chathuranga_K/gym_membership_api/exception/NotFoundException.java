package io.github.chathuranga_K.gym_membership_api.exception;

public class NotFoundException extends RuntimeException{

    // Constructor for NotFoundException that takes a resource name and its ID as parameters
    public NotFoundException(String resource, Long ResourceId) {
        super("Resource " + resource + " with ID " + ResourceId + " not found");
    }
}
