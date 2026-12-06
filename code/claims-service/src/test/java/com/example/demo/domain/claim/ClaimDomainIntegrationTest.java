
package com.example.demo.domain.claim;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@Tag("integration")
class ClaimDomainIntegrationTest {

    private Claim createValidClaim() {
        return new Claim(
                UUID.randomUUID(),
                UUID.randomUUID(),
                LocalDate.now().minusDays(1),
                "Kuala Lumpur",
                "Car accident caused damage to my vehicle",
                new BigDecimal("5000.00")
        );
    }

    @Test
    void shouldCreateClaimWithSubmittedStatus() {
        Claim claim = createValidClaim();

        assertNotNull(claim.getClaimId());
        assertEquals(ClaimStatus.SUBMITTED, claim.getStatus());
    }

    @Test
    void shouldAllowValidStatusTransition() {
        Claim claim = createValidClaim();

        claim.updateStatus(ClaimStatus.UNDER_REVIEW);

        assertEquals(ClaimStatus.UNDER_REVIEW, claim.getStatus());
    }

    @Test
    void shouldRejectInvalidStatusTransition() {
        Claim claim = createValidClaim();

        assertThrows(
                InvalidStatusTransitionException.class,
                () -> claim.updateStatus(ClaimStatus.APPROVED)
        );
    }

    @Test
    void shouldAllowClaimToBeClosedAfterApproval() {
        Claim claim = createValidClaim();

        claim.updateStatus(ClaimStatus.UNDER_REVIEW);
        claim.updateStatus(ClaimStatus.APPROVED);
        claim.updateStatus(ClaimStatus.CLOSED);

        assertEquals(ClaimStatus.CLOSED, claim.getStatus());
    }
}
