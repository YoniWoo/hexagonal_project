package com.simplecash.adapters.out.persistence.adapter;

import com.simplecash.adapters.out.persistence.entity.CompteJpaEntity;
import com.simplecash.adapters.out.persistence.mapper.CompteJpaToDomainMapper;
import com.simplecash.adapters.out.persistence.repository.CompteJpaRepository;
import com.simplecash.application.port.out.ComptePersistencePort;
import com.simplecash.domain.model.Compte;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ComptePersistenceAdapter implements ComptePersistencePort {

    private final CompteJpaRepository compteJpaRepository;
    private final CompteJpaToDomainMapper mapper;

    @Override
    public List<Compte> findAll() {
        return compteJpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Compte> findById(Long id) {
        return compteJpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Compte save(Compte compte) {
        CompteJpaEntity entity = mapper.toEntity(compte);
        CompteJpaEntity saved = compteJpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public void delete(Long id) {
        compteJpaRepository.deleteById(id);
    }

    @Override
    public List<Compte> findByClientId(Long clientId) {
        return compteJpaRepository.findByClientId(clientId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}
