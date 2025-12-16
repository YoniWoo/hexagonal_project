package com.simplecash.adapters.out.persistence.adapter;

import com.simplecash.adapters.out.persistence.entity.AgenceJpaEntity;
import com.simplecash.adapters.out.persistence.mapper.AgenceJpaToDomainMapper;
import com.simplecash.adapters.out.persistence.repository.AgenceJpaRepository;
import com.simplecash.application.port.out.AgencePersistencePort;
import com.simplecash.domain.model.Agence;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AgencePersistenceAdapter implements AgencePersistencePort {

    private final AgenceJpaRepository agenceJpaRepository;
    private final AgenceJpaToDomainMapper mapper;

    @Override
    public List<Agence> findAll() {
        return agenceJpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Agence> findById(String id) {
        return agenceJpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Agence save(Agence agence) {
        AgenceJpaEntity entity = mapper.toEntity(agence);
        AgenceJpaEntity saved = agenceJpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public void delete(String id) {
        agenceJpaRepository.deleteById(id);
    }
}

