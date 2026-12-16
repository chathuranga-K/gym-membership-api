package io.github.chathuranga_K.gym_membership_api.model;

public class PremiumMembership extends Membership{
    // default constructor
    public PremiumMembership() {}

    // Parameterized constructor
    public PremiumMembership(long membershipID, String membershipType) {
        super(membershipID, membershipType);
    }

    // weekly booking limit for premium membership
    @Override
    public int weeklyBookingLimit() {
        return 6;
    }
}
