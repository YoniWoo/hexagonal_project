package com.simplecash.adapters.out.persistence.adapter;

import com.simplecash.adapters.out.persistence.entity.ConseillerJpaEntity;
import com.simplecash.adapters.out.persistence.mapper.ConseillerJpaToDomainMapper;
import com.simplecash.adapters.out.persistence.repository.ConseillerJpaRepository;
import com.simplecash.application.port.out.ConseillerPersistencePort;
import com.simplecash.domain.model.Conseiller;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ConseillerPersistenceAdapter implements ConseillerPersistencePort {

    private final ConseillerJpaRepository conseillerJpaRepository;
    private final ConseillerJpaToDomainMapper mapper;

    @Override
    public List<Conseiller> findAll() {
        return conseillerJpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Conseiller> findById(Long id) {
        return conseillerJpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Conseiller save(Conseiller conseiller) {
        ConseillerJpaEntity entity = mapper.toEntity(conseiller);
        ConseillerJpaEntity saved = conseillerJpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public void delete(Long id) {
        conseillerJpaRepository.deleteById(id);
    }

    @Override
    public List<Conseiller> findByAgenceId(String agenceId) {
        return conseillerJpaRepository.findByAgenceId(agenceId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}
