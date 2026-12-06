
package com.example.demo.domain.claim;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ClaimStatusTest {

    private Claim createClaim() {
        return new Claim(
                UUID.randomUUID(),
                UUID.randomUUID(),
                LocalDate.now(),
                "Kuala Lumpur",
                "Minor road accident",
                new BigDecimal("1000")
        );
    }

    @Test
    void shouldAllowSubmittedToUnderReview() {
        Claim claim = createClaim();

        claim.updateStatus(ClaimStatus.UNDER_REVIEW);

        assertEquals(ClaimStatus.UNDER_REVIEW, claim.getStatus());
    }

    @Test
    void shouldAllowSubmittedToRejected() {
        Claim claim = createClaim();

        claim.updateStatus(ClaimStatus.REJECTED);

        assertEquals(ClaimStatus.REJECTED, claim.getStatus());
    }

    @Test
    void shouldRejectSubmittedToApproved() {
        Claim claim = createClaim();

        assertThrows(InvalidStatusTransitionException.class,
                () -> claim.updateStatus(ClaimStatus.APPROVED));
    }

    @Test
    void shouldAllowUnderReviewToApproved() {
        Claim claim = createClaim();
        claim.updateStatus(ClaimStatus.UNDER_REVIEW);

        claim.updateStatus(ClaimStatus.APPROVED);

        assertEquals(ClaimStatus.APPROVED, claim.getStatus());
    }

    @Test
    void shouldAllowApprovedToClosed() {
        Claim claim = createClaim();
        claim.updateStatus(ClaimStatus.UNDER_REVIEW);
        claim.updateStatus(ClaimStatus.APPROVED);

        claim.updateStatus(ClaimStatus.CLOSED);

        assertEquals(ClaimStatus.CLOSED, claim.getStatus());
    }

    @Test
    void shouldRejectAnyTransitionFromClosed() {
        Claim claim = createClaim();
        claim.updateStatus(ClaimStatus.UNDER_REVIEW);
        claim.updateStatus(ClaimStatus.APPROVED);
        claim.updateStatus(ClaimStatus.CLOSED);

        assertFalse(claim.getStatus().canTransitionTo(ClaimStatus.SUBMITTED));
        assertFalse(claim.getStatus().canTransitionTo(ClaimStatus.UNDER_REVIEW));
        assertFalse(claim.getStatus().canTransitionTo(ClaimStatus.APPROVED));
        assertFalse(claim.getStatus().canTransitionTo(ClaimStatus.REJECTED));
        assertFalse(claim.getStatus().canTransitionTo(ClaimStatus.CLOSED));
    }
}
