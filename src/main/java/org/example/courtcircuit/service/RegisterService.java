package org.example.courtcircuit.service;

import org.example.courtcircuit.dataAccess.dao.ClientDataAccess;
import org.example.courtcircuit.dataAccess.dao.LocalityDataAccess;
import org.example.courtcircuit.model.Client;
import org.example.courtcircuit.model.Locality;
import org.example.courtcircuit.model.RegisterForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegisterService {
    private final ClientDataAccess clientDataAccess;
    private final LocalityDataAccess localityDataAccess;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public RegisterService(ClientDataAccess clientDataAccess,
                           LocalityDataAccess localityDataAccess,
                           PasswordEncoder passwordEncoder) {
        this.clientDataAccess = clientDataAccess;
        this.localityDataAccess = localityDataAccess;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Locality> getLocalities() {
        return localityDataAccess.getLocalities();
    }

    public boolean localityExists(Integer localityId) {
        return localityDataAccess.findById(localityId) != null;
    }

    public boolean isUsernameTaken(String username) {
        return clientDataAccess.findByLogin(username) != null;
    }

    public Client register(RegisterForm form) {
        Client client = new Client();

        client.setLogin(form.getUsername());
        client.setPasswordHash(passwordEncoder.encode(form.getPassword()));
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
