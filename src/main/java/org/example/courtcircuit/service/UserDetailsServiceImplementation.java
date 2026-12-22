package org.example.courtcircuit.service;

import org.example.courtcircuit.dataAccess.dao.ClientDataAccess;
import org.example.courtcircuit.model.Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

// Used by Spring Security to find the client who is logging in
@Service
public class UserDetailsServiceImplementation implements UserDetailsService {
    private final ClientDataAccess clientDataAccess;

    @Autowired
    public UserDetailsServiceImplementation(ClientDataAccess clientDataAccess) {
        this.clientDataAccess = clientDataAccess;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        Client client = clientDataAccess.findByLogin(username);

        if (client == null) {
            throw new UsernameNotFoundException("Unknown username");
        }

        return User.withUsername(client.getLogin())
                .password(client.getPasswordHash())
                .roles("USER")
                .build();
    }
}
