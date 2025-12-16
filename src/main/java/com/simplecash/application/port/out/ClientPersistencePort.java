package com.simplecash.application.port.out;

import com.simplecash.domain.model.Client;

import java.util.List;
import java.util.Optional;

public interface ClientPersistencePort {
    List<Client> findAll();
    Optional<Client> findById(Long id);
    Client save(Client client);
    void delete(Long id);
    List<Client> findByConseillerId(Long conseillerId);
}
