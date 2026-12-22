package org.example.courtcircuit.dataAccess.dao;

import org.example.courtcircuit.model.Client;

public interface ClientDataAccess {
    Client save(Client client);

    // Returns null when the client does not exist
    Client findByLogin(String login);
}
