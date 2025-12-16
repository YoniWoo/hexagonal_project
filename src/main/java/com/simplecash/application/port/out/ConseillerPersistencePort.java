package com.simplecash.application.port.out;

import com.simplecash.domain.model.Conseiller;

import java.util.List;
import java.util.Optional;

public interface ConseillerPersistencePort {
    List<Conseiller> findAll();
    Optional<Conseiller> findById(Long id);
    Conseiller save(Conseiller conseiller);
    void delete(Long id);
    List<Conseiller> findByAgenceId(String agenceId);
}

