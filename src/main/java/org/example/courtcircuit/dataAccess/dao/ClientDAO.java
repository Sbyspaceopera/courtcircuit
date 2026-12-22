package org.example.courtcircuit.dataAccess.dao;

import org.example.courtcircuit.dataAccess.entity.ClientEntity;
import org.example.courtcircuit.dataAccess.repository.ClientRepository;
import org.example.courtcircuit.dataAccess.util.ClientMapper;
import org.example.courtcircuit.model.Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ClientDAO implements ClientDataAccess {
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Autowired
    public ClientDAO(ClientRepository clientRepository, ClientMapper clientMapper) {
        this.clientRepository = clientRepository;
        this.clientMapper = clientMapper;
    }

    @Override
    public Client save(Client client) {
        ClientEntity clientEntity = clientMapper.clientModelToClientEntity(client);

        return clientMapper.clientEntityToClientModel(clientRepository.save(clientEntity));
    }

    @Override
    public Client findByLogin(String login) {
        return clientMapper.clientEntityToClientModel(clientRepository.findByLogin(login));
    }
}
