package com.simplecash.adapters.out.persistence.adapter;

import com.simplecash.adapters.out.persistence.entity.ClientJpaEntity;
import com.simplecash.adapters.out.persistence.mapper.ClientJpaToDomainMapper;
import com.simplecash.adapters.out.persistence.repository.ClientJpaRepository;
import com.simplecash.application.port.out.ClientPersistencePort;
import com.simplecash.domain.model.Client;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ClientPersistenceAdapter implements ClientPersistencePort {

    private final ClientJpaRepository clientJpaRepository;
    private final ClientJpaToDomainMapper mapper;

    @Override
    public List<Client> findAll() {
        return clientJpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Client> findById(Long id) {
        return clientJpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Client save(Client client) {
        ClientJpaEntity entity = mapper.toEntity(client);
        ClientJpaEntity saved = clientJpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public void delete(Long id) {
        clientJpaRepository.deleteById(id);
    }

    @Override
    public List<Client> findByConseillerId(Long conseillerId) {
        return clientJpaRepository.findByConseillerId(conseillerId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}
