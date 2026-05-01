package com.futurosuave.captiveportal.service;

public interface UnifiAuthorizationClient {
    boolean authorizeGuest(String macAddress, int authorizeMinutes);
}
