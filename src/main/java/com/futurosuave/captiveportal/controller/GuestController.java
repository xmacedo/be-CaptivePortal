package com.futurosuave.captiveportal.controller;

import com.futurosuave.captiveportal.model.GuestRegistrationRequest;
import com.futurosuave.captiveportal.model.GuestRegistrationResponse;
import com.futurosuave.captiveportal.service.GuestRegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/guest")
public class GuestController {

    private final GuestRegistrationService guestRegistrationService;

    public GuestController(GuestRegistrationService guestRegistrationService) {
        this.guestRegistrationService = guestRegistrationService;
    }

    @PostMapping("/register")
    public ResponseEntity<GuestRegistrationResponse> register(@Valid @RequestBody GuestRegistrationRequest request) {
        return ResponseEntity.ok(guestRegistrationService.register(request));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("ok");
    }
}
