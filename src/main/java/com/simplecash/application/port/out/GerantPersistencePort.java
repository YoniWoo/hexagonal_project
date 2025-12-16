package com.simplecash.application.port.out;

import com.simplecash.domain.model.Gerant;

import java.util.List;
import java.util.Optional;

public interface GerantPersistencePort {
    List<Gerant> findAll();
    Optional<Gerant> findById(Long id);
    Gerant save(Gerant gerant);
    void delete(Long id);
}
