package io.github.chathuranga_K.gym_membership_api.model;

public abstract class Membership {
    // Membership properties
    private Long membershipID;
    private String membershipType;

    // default constructor
    public Membership() {}

    // Parameterized constructor
    public Membership(Long membershipID, String membershipType) {
        this.membershipID = membershipID;
        this.membershipType = membershipType;
    }

    // MembershipID
    public Long getMembershipID() {
        return membershipID;
    }

    // MembershipType
    public String getMembershipType() {
        return membershipType;
    }

    // set weekly booking limit
    public abstract int weeklyBookingLimit();
}
