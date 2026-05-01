package com.futurosuave.captiveportal.exception;

public class UnifiAuthorizationException extends RuntimeException {
    private final Long registrationId;

    public UnifiAuthorizationException(String message) {
        this(message, null, null);
    }

    public UnifiAuthorizationException(String message, Throwable cause) {
        this(message, null, cause);
    }

    public UnifiAuthorizationException(String message, Long registrationId, Throwable cause) {
        super(message, cause);
        this.registrationId = registrationId;
    }

    public Long getRegistrationId() {
        return registrationId;
    }
}
