package io.github.chathuranga_K.gym_membership_api.model;

public class PremiumMembership extends Membership{
    // default constructor
    public PremiumMembership() {}

    // Parameterized constructor
    public PremiumMembership(long membershipID, String membershipType) {
        super(membershipID, membershipType);
    }
}
