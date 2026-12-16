package io.github.chathuranga_K.gym_membership_api.model;

public class BasicMembership extends Membership {
    // default constructor
    public BasicMembership() {}

    // Parameterized constructor
    public BasicMembership(long membershipID, String membershipType) {
        super(membershipID, membershipType);
    }

    // weekly booking limit for basic membership
    @Override
    public int weeklyBookingLimit() {
        return 3;
    }
}
