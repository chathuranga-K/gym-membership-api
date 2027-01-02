package io.github.chathuranga_K.gym_membership_api;

import io.github.chathuranga_K.gym_membership_api.model.BasicMembership;
import io.github.chathuranga_K.gym_membership_api.model.PremiumMembership;
import io.github.chathuranga_K.gym_membership_api.model.StudentMembership;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MembershipTest {

    // Test for BasicMembership to check weekly booking limit
    @Test
    public void basicMembershipTest() {
        BasicMembership basicMembership = new BasicMembership(106L, "Basic");
        assertTrue(basicMembership.weeklyBookingLimit() == 3);
    }

    // Test for StudentMembership to check weekly booking limit
    @Test
    public void studentMembershipTest() {
        StudentMembership studentMembership = new StudentMembership(107L, "Student");
        assertTrue(studentMembership.weeklyBookingLimit() == 4);
    }

    // Test for PremiumMembership to check weekly booking limit
    @Test
    public void premiumMembershipTest() {
        PremiumMembership premiumMembership = new PremiumMembership(108L, "Premium");
    }
}