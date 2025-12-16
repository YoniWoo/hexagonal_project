package com.simplecash.application.port.out;

import com.simplecash.domain.model.Agence;

import java.util.List;
import java.util.Optional;

public interface AgencePersistencePort {
    List<Agence> findAll();
    Optional<Agence> findById(String id);
    Agence save(Agence agence);
    void delete(String id);
}

