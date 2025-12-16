package com.simplecash.adapters.out.persistence.adapter;

import com.simplecash.adapters.out.persistence.entity.GerantJpaEntity;
import com.simplecash.adapters.out.persistence.mapper.GerantJpaToDomainMapper;
import com.simplecash.adapters.out.persistence.repository.GerantJpaRepository;
import com.simplecash.application.port.out.GerantPersistencePort;
import com.simplecash.domain.model.Gerant;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class GerantPersistenceAdapter implements GerantPersistencePort {

    private final GerantJpaRepository gerantJpaRepository;
    private final GerantJpaToDomainMapper mapper;

    @Override
    public List<Gerant> findAll() {
        return gerantJpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Gerant> findById(Long id) {
        return gerantJpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Gerant save(Gerant gerant) {
        GerantJpaEntity entity = mapper.toEntity(gerant);
        GerantJpaEntity saved = gerantJpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public void delete(Long id) {
        gerantJpaRepository.deleteById(id);
    }
}
