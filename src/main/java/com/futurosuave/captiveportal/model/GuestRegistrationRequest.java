package com.futurosuave.captiveportal.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record GuestRegistrationRequest(
        @NotBlank String fullName,
        String email,
        String phone,
        String documentId,
        @NotBlank String macAddress,
        String ipAddress,
        @NotBlank String termsVersion,
        @NotNull Boolean acceptedTerms) {
}
