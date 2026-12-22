package org.example.courtcircuit.dataAccess.repository;

import org.example.courtcircuit.dataAccess.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<ClientEntity, Integer> {
    // needed for user login
    ClientEntity findByLogin(String login);
}
