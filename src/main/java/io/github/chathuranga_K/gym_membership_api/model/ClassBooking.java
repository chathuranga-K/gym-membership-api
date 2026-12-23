package io.github.chathuranga_K.gym_membership_api.model;

// import to store date time
import java.time.LocalDateTime;

public class ClassBooking {
    private Long bookingId;
    private Member member;
    private FitnessClass fitnessClass;
    private LocalDateTime bookingDateTime;

    // Default constructor
    public ClassBooking() {}

    // Parameterized constructor
    public ClassBooking(Long bookingId, Member member, FitnessClass fitnessClass, LocalDateTime bookingDateTime) {
        this.bookingId = bookingId;
        this.member = member;
        this.fitnessClass = fitnessClass;
        this.bookingDateTime = bookingDateTime;
    }

    // bookingId
    public Long getBookingId() {
        return bookingId;}
    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;}

    // member
    public Member getMember() {
        return member;}
    public void setMember(Member member) {
        this.member = member;}

    // fitnessClass
    public FitnessClass getFitnessClass() {
        return fitnessClass;}
    public void setFitnessClass(FitnessClass fitnessClass) {
        this.fitnessClass = fitnessClass;}

    // bookingDateTime
    public LocalDateTime getBookingDateTime() {
        return bookingDateTime;}
    public void setBookingDateTime(LocalDateTime bookingDateTime) {
        this.bookingDateTime = bookingDateTime;}
}
