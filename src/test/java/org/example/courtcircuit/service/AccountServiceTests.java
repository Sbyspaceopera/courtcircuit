package org.example.courtcircuit.service;

import org.example.courtcircuit.dataAccess.dao.ClientDataAccess;
import org.example.courtcircuit.dataAccess.dao.LocalityDataAccess;
import org.example.courtcircuit.model.AccountForm;
import org.example.courtcircuit.model.Client;
import org.example.courtcircuit.model.Locality;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccountServiceTests {
    @Mock
    private ClientDataAccess clientDataAccess;

    @Mock
    private LocalityDataAccess localityDataAccess;

    @InjectMocks
    private AccountService accountService;

    private Client alice;
    private Locality namur;

    @BeforeEach
    void setUp() {
        namur = new Locality();
        namur.setId(1);

        alice = new Client();
        alice.setId(7);
        alice.setLogin("alice");
        alice.setPasswordHash("hash");
        alice.setFirstName("Alice");
        alice.setLocality(namur);
        when(clientDataAccess.findByLogin("alice")).thenReturn(alice);
    }

    @Test
    void formContainsCurrentValues() {
        AccountForm form = accountService.createForm("alice");

        assertEquals("Alice", form.getFirstName());
        assertEquals(1, form.getLocalityId());
    }

    @Test
    void updateChangesInformationButNotLoginOrPassword() {
        AccountForm form = new AccountForm();
        form.setFirstName("Alicia");
        form.setCompany("Les Lilas");
        form.setBox(" ");
        form.setLocalityId(1);
        when(localityDataAccess.findById(1)).thenReturn(namur);

        accountService.update("alice", form);

        verify(clientDataAccess).save(alice);
        assertEquals("Alicia", alice.getFirstName());
        assertEquals("Les Lilas", alice.getCompany());
        assertNull(alice.getBox());
        assertSame(namur, alice.getLocality());
        assertEquals(7, alice.getId());
        assertEquals("alice", alice.getLogin());
        assertEquals("hash", alice.getPasswordHash());
    }
}
