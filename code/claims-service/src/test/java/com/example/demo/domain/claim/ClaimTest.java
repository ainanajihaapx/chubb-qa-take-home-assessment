
package com.example.demo.domain.claim;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ClaimTest {

    private Claim createValidClaim() {
        return new Claim(
                UUID.randomUUID(),
                UUID.randomUUID(),
                LocalDate.now(),
                "Kuala Lumpur",
                "Minor road accident",
                new BigDecimal("1000.00")
        );
    }

    @Test
    void shouldCreateClaimWithValidDetails() {
        Claim claim = createValidClaim();

        assertEquals(ClaimStatus.SUBMITTED, claim.getStatus());
        assertEquals("Kuala Lumpur", claim.getIncidentLocation());
        assertEquals("Minor road accident", claim.getDescription());
        assertEquals(new BigDecimal("1000.00"), claim.getClaimAmount());
        assertEquals(1, claim.getDomainEvents().size());
    }

    @Test
    void shouldRejectFutureIncidentDate() {
        assertThrows(InvalidClaimException.class, () ->
                new Claim(
                        UUID.randomUUID(),
                        UUID.randomUUID(),
                        LocalDate.now().plusDays(1),
                        "Kuala Lumpur",
                        "Minor road accident",
                        new BigDecimal("1000")
                )
        );
    }

    @Test
    void shouldRejectLocationShorterThanFiveCharacters() {
        assertThrows(InvalidClaimException.class, () ->
                new Claim(
                        UUID.randomUUID(),
                        UUID.randomUUID(),
                        LocalDate.now(),
                        "KL",
                        "Minor road accident",
                        new BigDecimal("1000")
                )
        );
    }

    @Test
    void shouldRejectDescriptionShorterThanTenCharacters() {
        assertThrows(InvalidClaimException.class, () ->
                new Claim(
                        UUID.randomUUID(),
                        UUID.randomUUID(),
                        LocalDate.now(),
                        "Kuala Lumpur",
                        "Too short",
                        new BigDecimal("1000")
                )
        );
    }

    @Test
    void shouldRejectZeroClaimAmount() {
        assertThrows(InvalidClaimException.class, () ->
                new Claim(
                        UUID.randomUUID(),
                        UUID.randomUUID(),
                        LocalDate.now(),
                        "Kuala Lumpur",
                        "Minor road accident",
                        BigDecimal.ZERO
                )
        );
    }

    @Test
    void shouldRejectClaimAmountAboveMaximum() {
        assertThrows(InvalidClaimException.class, () ->
                new Claim(
                        UUID.randomUUID(),
                        UUID.randomUUID(),
                        LocalDate.now(),
                        "Kuala Lumpur",
                        "Minor road accident",
                        new BigDecimal("1000000.01")
                )
        );
    }

    @Test
    void shouldAcceptMaximumClaimAmount() {
        Claim claim = new Claim(
                UUID.randomUUID(),
                UUID.randomUUID(),
                LocalDate.now(),
                "Kuala Lumpur",
                "Minor road accident",
                new BigDecimal("1000000")
        );

        assertEquals(new BigDecimal("1000000"), claim.getClaimAmount());
    }

    @Test
    void shouldTrimLocationAndDescription() {
        Claim claim = new Claim(
                UUID.randomUUID(),
                UUID.randomUUID(),
                LocalDate.now(),
                "  Kuala Lumpur  ",
                "  Minor road accident  ",
                new BigDecimal("1000")
        );

        assertEquals("Kuala Lumpur", claim.getIncidentLocation());
        assertEquals("Minor road accident", claim.getDescription());
    }
}
