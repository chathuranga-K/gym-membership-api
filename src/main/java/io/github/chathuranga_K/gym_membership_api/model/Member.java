package io.github.chathuranga_K.gym_membership_api.model;

public class Member {
    private long memberID;
    private String name;
    private String email;
    private Membership membership;

    // default constructor
    public Member() {}

    // parameterized constructor
    public Member(long MemberID, String name, String email, Membership membership) {
        this.memberID = MemberID;
        this.name = name;
        this.email = email;
        this.membership = membership;
    }

    // MemberID getter and setter
    public long getMemberID() {
        return memberID;}
    public void setMemberID(long memberID) {
        this.memberID = memberID;}

    // Name getter and setter
    public String getName() {
        return name;}
    public void setName(String name) {
        this.name = name;}

    // Email getter and setter
    public String getEmail() {
        return email;}
    public void setEmail(String email) {
        this.email = email;}

    // Membership getter and setter
    public Membership getMembership() {
        return membership;}
    public void setMembership(Membership membership) {
        this.membership = membership;}
}
