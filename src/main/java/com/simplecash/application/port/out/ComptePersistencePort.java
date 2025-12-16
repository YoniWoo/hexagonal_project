package com.simplecash.application.port.out;

import com.simplecash.domain.model.Compte;

import java.util.List;
import java.util.Optional;

public interface ComptePersistencePort {
    List<Compte> findAll();
    Optional<Compte> findById(Long id);
    Compte save(Compte compte);
    void delete(Long id);
    List<Compte> findByClientId(Long clientId);
}
