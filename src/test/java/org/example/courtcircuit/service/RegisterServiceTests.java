// Written by claude Opus 5.5
package org.example.courtcircuit.service;

import org.example.courtcircuit.dataAccess.dao.ClientDataAccess;
import org.example.courtcircuit.dataAccess.dao.LocalityDataAccess;
import org.example.courtcircuit.model.Client;
import org.example.courtcircuit.model.Locality;
import org.example.courtcircuit.model.RegisterForm;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RegisterServiceTests {
    @Mock
    private ClientDataAccess clientDataAccess;

    @Mock
    private LocalityDataAccess localityDataAccess;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private RegisterService registerService;

    @Test
    void registerSavesClientWithHashedPassword() {
        RegisterForm form = new RegisterForm();
        form.setUsername("david");
        form.setPassword("password123");
        form.setCompany(" ");
        form.setBox("");
        form.setLocalityId(1);
        Locality namur = new Locality();
        when(passwordEncoder.encode("password123")).thenReturn("hash");
        when(localityDataAccess.findById(1)).thenReturn(namur);

        registerService.register(form);

        ArgumentCaptor<Client> saved = ArgumentCaptor.forClass(Client.class);
        verify(clientDataAccess).save(saved.capture());
        assertEquals("david", saved.getValue().getLogin());
        assertEquals("hash", saved.getValue().getPasswordHash());
        assertNull(saved.getValue().getCompany());
        assertNull(saved.getValue().getBox());
        assertSame(namur, saved.getValue().getLocality());
    }

    @Test
    void usernameIsTakenOnlyWhenClientExists() {
        when(clientDataAccess.findByLogin("alice")).thenReturn(new Client());

        assertTrue(registerService.isUsernameTaken("alice"));
        assertFalse(registerService.isUsernameTaken("david"));
    }

    @Test
    void localityExistsOnlyWhenFound() {
        when(localityDataAccess.findById(1)).thenReturn(new Locality());

        assertTrue(registerService.localityExists(1));
        assertFalse(registerService.localityExists(999));
    }
}
