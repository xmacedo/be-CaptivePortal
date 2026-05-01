package com.futurosuave.captiveportal.service;

import com.futurosuave.captiveportal.config.UnifiProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;
import java.util.Map;

public class UnifiAuthorizationHttpClient  implements UnifiAuthorizationClient {

    private static final Logger LOGGER = LoggerFactory.getLogger(UnifiAuthorizationHttpClient.class);

    private final RestClient restClient;
    private final UnifiProperties unifiProperties;

    public UnifiAuthorizationHttpClient(RestClient restClient, UnifiProperties unifiProperties) {
        this.restClient = restClient;
        this.unifiProperties = unifiProperties;
    }

    @Override
    public boolean authorizeGuest(String macAddress, int authorizeMinutes) {
        String endpoint = "%s/proxy/network/api/s/%s/cmd/stamgr".formatted(
                unifiProperties.baseUrl(),
                unifiProperties.site()
        );

        Map<String, Object> payload = Map.of(
                "cmd", "authorize-guest",
                "mac", macAddress,
                "minutes", authorizeMinutes
        );

        try {
            restClient.post()
                    .uri(endpoint)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(payload)
                    .retrieve()
                    .toBodilessEntity();
            return true;
        } catch (Exception exception) {
            LOGGER.error("Falha ao autorizar guest no UniFi para MAC {}", macAddress, exception);
            return false;
        }
    }
}
