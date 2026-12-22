package org.example.courtcircuit.service;

import org.example.courtcircuit.dataAccess.dao.ClientDataAccess;
import org.example.courtcircuit.dataAccess.dao.LocalityDataAccess;
import org.example.courtcircuit.model.AccountForm;
import org.example.courtcircuit.model.Client;
import org.example.courtcircuit.model.Locality;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {
    private final ClientDataAccess clientDataAccess;
    private final LocalityDataAccess localityDataAccess;

    @Autowired
    public AccountService(ClientDataAccess clientDataAccess, LocalityDataAccess localityDataAccess) {
        this.clientDataAccess = clientDataAccess;
        this.localityDataAccess = localityDataAccess;
    }

    public List<Locality> getLocalities() {
        return localityDataAccess.getLocalities();
    }

    public boolean localityExists(Integer localityId) {
        return localityDataAccess.findById(localityId) != null;
    }

    // Form filled with the current values of the client
    public AccountForm createForm(String login) {
        Client client = clientDataAccess.findByLogin(login);
        AccountForm form = new AccountForm();

        form.setFirstName(client.getFirstName());
        form.setLastName(client.getLastName());
        form.setEmail(client.getEmail());
        form.setPhone(client.getPhone());
        form.setCompany(client.getCompany());
        form.setStreetName(client.getStreetName());
        form.setNumInStreet(client.getNumInStreet());
        form.setBox(client.getBox());
        form.setLocalityId(client.getLocality().getId());

        return form;
    }

    // The id, the login and the password of the client do not change
    public Client update(String login, AccountForm form) {
        Client client = clientDataAccess.findByLogin(login);

        client.setFirstName(form.getFirstName());
        client.setLastName(form.getLastName());
        client.setEmail(form.getEmail());
        client.setPhone(form.getPhone());
        client.setCompany(form.getCompany() == null || form.getCompany().isBlank() ? null : form.getCompany());
        client.setStreetName(form.getStreetName());
        client.setNumInStreet(form.getNumInStreet());
        client.setBox(form.getBox() == null || form.getBox().isBlank() ? null : form.getBox());
        client.setLocality(localityDataAccess.findById(form.getLocalityId()));

        return clientDataAccess.save(client);
    }
}
