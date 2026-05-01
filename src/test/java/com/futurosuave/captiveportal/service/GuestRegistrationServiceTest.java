package com.futurosuave.captiveportal.service;

import com.futurosuave.captiveportal.config.UnifiProperties;
import com.futurosuave.captiveportal.exception.UnifiAuthorizationException;
import com.futurosuave.captiveportal.model.GuestAccessLog;
import com.futurosuave.captiveportal.model.GuestRegistrationRequest;
import com.futurosuave.captiveportal.model.GuestRegistrationResponse;
import com.futurosuave.captiveportal.repository.GuestAccessLogRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GuestRegistrationServiceTest {

    @Mock
    private GuestAccessLogRepository repository;

    @Mock
    private UnifiAuthorizationClient unifiClient;

    private GuestRegistrationService service;

    @BeforeEach
    void setup() {
        UnifiProperties properties = new UnifiProperties("https://unifi.local", "user", "pass", "default", 120);
        service = new GuestRegistrationService(repository, unifiClient, properties);
    }

    @Test
    void shouldPersistAndAuthorize() {
        GuestAccessLog saved = mock(GuestAccessLog.class);
        when(saved.getId()).thenReturn(10L);
        when(repository.save(any(GuestAccessLog.class))).thenReturn(saved);
        when(unifiClient.authorizeGuest(anyString(), anyInt())).thenReturn(true);

        GuestRegistrationRequest request = new GuestRegistrationRequest(
                "João Teste", "joao@teste.com", "9999-9999", "123", "AA:BB:CC:DD:EE:FF", "192.168.1.10", "v1", true
        );

        GuestRegistrationResponse response = service.register(request);

        ArgumentCaptor<GuestAccessLog> captor = ArgumentCaptor.forClass(GuestAccessLog.class);
        verify(repository).save(captor.capture());
        verify(unifiClient).authorizeGuest("AA:BB:CC:DD:EE:FF", 120);

        assertEquals("João Teste", captor.getValue().getFullName());
        assertTrue(response.authorized());
        assertEquals(10L, response.id());
    }

    @Test
    void shouldThrowWhenUnifiAuthorizationFails() {
        GuestAccessLog saved = mock(GuestAccessLog.class);
        when(saved.getId()).thenReturn(20L);
        when(repository.save(any(GuestAccessLog.class))).thenReturn(saved);
        doThrow(new RuntimeException("timeout")).when(unifiClient).authorizeGuest(anyString(), anyInt());

        GuestRegistrationRequest request = new GuestRegistrationRequest(
                "Maria Teste", null, null, null, "AA:AA:AA:AA:AA:AA", "10.0.0.2", "v1", true
        );

        UnifiAuthorizationException exception = assertThrows(UnifiAuthorizationException.class, () -> service.register(request));
        assertEquals(20L, exception.getRegistrationId());
    }

}
