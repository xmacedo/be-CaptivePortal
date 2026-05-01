package com.futurosuave.captiveportal.service;

import com.futurosuave.captiveportal.config.UnifiProperties;
import com.futurosuave.captiveportal.exception.UnifiAuthorizationException;
import com.futurosuave.captiveportal.model.GuestAccessLog;
import com.futurosuave.captiveportal.model.GuestRegistrationRequest;
import com.futurosuave.captiveportal.model.GuestRegistrationResponse;
import com.futurosuave.captiveportal.repository.GuestAccessLogRepository;
import org.springframework.stereotype.Service;

@Service
public class GuestRegistrationService {

    private final GuestAccessLogRepository guestAccessLogRepository;
    private final UnifiAuthorizationClient unifiAuthorizationClient;
    private final UnifiProperties unifiProperties;

    public GuestRegistrationService(GuestAccessLogRepository guestAccessLogRepository,
                                    UnifiAuthorizationClient unifiAuthorizationClient,
                                    UnifiProperties unifiProperties) {
        this.guestAccessLogRepository = guestAccessLogRepository;
        this.unifiAuthorizationClient = unifiAuthorizationClient;
        this.unifiProperties = unifiProperties;
    }

    public GuestRegistrationResponse register(GuestRegistrationRequest request) {
        GuestAccessLog log = new GuestAccessLog();
        log.setFullName(request.fullName());
        log.setEmail(request.email());
        log.setPhone(request.phone());
        log.setDocumentId(request.documentId());
        log.setMacAddress(request.macAddress());
        log.setIpAddress(request.ipAddress());
        log.setTermsVersion(request.termsVersion());
        log.setAcceptedTerms(Boolean.TRUE.equals(request.acceptedTerms()));

        GuestAccessLog saved = guestAccessLogRepository.save(log);

        int authorizeMinutes = unifiProperties.authorizeMinutes() == null ? 480 : unifiProperties.authorizeMinutes();
        try {
            boolean authorized = unifiAuthorizationClient.authorizeGuest(request.macAddress(), authorizeMinutes);
            String message = authorized
                    ? "Acesso autorizado com sucesso"
                    : "Registro salvo, mas não foi possível autorizar no UniFi";

            return new GuestRegistrationResponse(saved.getId(), authorized, message, "/success");
        } catch (RuntimeException e) {
            throw new UnifiAuthorizationException("Falha ao autorizar no UniFi", saved.getId(), e);
        }
    }
}
