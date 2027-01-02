package io.github.chathuranga_K.gym_membership_api.model;

public class StudentMembership extends Membership {
    // default constructor
    public StudentMembership() {}

    // Parameterized constructor
    public StudentMembership(Long membershipID, String membershipType) {
        super(membershipID, membershipType);
    }

    // weekly booking limit for student membership
    @Override
    public int weeklyBookingLimit() {
        return 4;
    }
}
