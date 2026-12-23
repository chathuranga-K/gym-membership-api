package io.github.chathuranga_K.gym_membership_api.model;

public class StudnetMembership extends Membership {
    // default constructor
    public StudnetMembership() {}

    // Parameterized constructor
    public StudnetMembership(Long membershipID, String membershipType) {
        super(membershipID, membershipType);
    }

    // weekly booking limit for student membership
    @Override
    public int weeklyBookingLimit() {
        return 4;
    }
}
