package org.example.courtcircuit.dataAccess.util;

import org.example.courtcircuit.dataAccess.entity.ClientEntity;
import org.example.courtcircuit.model.Client;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = LocalityMapper.class)
public interface ClientMapper {
    ClientEntity clientModelToClientEntity(Client client);

    Client clientEntityToClientModel(ClientEntity clientEntity);
}
