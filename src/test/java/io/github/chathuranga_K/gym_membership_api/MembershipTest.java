package io.github.chathuranga_K.gym_membership_api;

import io.github.chathuranga_K.gym_membership_api.model.BasicMembership;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MembershipTest {
    // Test for BasicMembership class
    @Test
    public void basicMembershipTest() {
        BasicMembership basicMembership = new BasicMembership(106L, "Basic");
        assertTrue(basicMembership.weeklyBookingLimit() == 3);
    }
}
