package io.github.chathuranga_K.gym_membership_api.model;

public abstract class Membership {
    // Membership properties
    private long membershipID;
    private String membershipType;

    // default constructor
    public Membership() {}

    // Parameterized constructor
    public Membership(long membershipID, String membershipType) {
        this.membershipID = membershipID;
        this.membershipType = membershipType;
    }

    // MembershipID
    public long getMembershipID() {
        return membershipID;
    }

    // MembershipType
    public String getMembershipType() {
        return membershipType;
    }

    public abstract int weeklyBookingLimit();
}
