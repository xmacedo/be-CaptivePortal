package com.futurosuave.captiveportal.model;

public record GuestRegistrationResponse(
        Long id,
        boolean authorized,
        String message,
        String redirectUrl
) {
}
