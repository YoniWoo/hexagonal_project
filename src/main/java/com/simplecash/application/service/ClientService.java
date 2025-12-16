package com.simplecash.application.service;

import com.simplecash.application.port.in.ClientUseCase;
import com.simplecash.application.port.out.ClientPersistencePort;
import com.simplecash.application.port.out.ConseillerPersistencePort;
import com.simplecash.domain.model.Client;
import com.simplecash.domain.model.Conseiller;
import com.simplecash.dto.ClientCreateDTO;
import com.simplecash.dto.ClientDTO;
import com.simplecash.dto.ClientUpdateDTO;
import com.simplecash.mapper.ClientMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class ClientService implements ClientUseCase {

    private final ClientPersistencePort clientPersistence;
    private final ConseillerPersistencePort conseillerPersistence;
    private final ClientMapper clientMapper;

    @Override
    public List<ClientDTO> getAll() {
        return clientPersistence.findAll()
                .stream()
                .map(clientMapper::toDto)
                .toList();
    }

    @Override
    public ClientDTO create(ClientCreateDTO createDto) {
        Client client = clientMapper.toEntity(createDto);

        if (createDto.conseillerId() != null) {
            Conseiller conseiller = conseillerPersistence.findById(createDto.conseillerId())
                    .orElseThrow(() -> new RuntimeException("Conseiller introuvable pour id " + createDto.conseillerId()));
            client.setConseiller(conseiller);
        }

        Client saved = clientPersistence.save(client);
        return clientMapper.toDto(saved);
    }

    @Override
    public Optional<ClientDTO> getById(Long id) {
        return clientPersistence.findById(id)
                .map(clientMapper::toDto);
    }

    @Override
    public Optional<ClientDTO> update(Long id, ClientUpdateDTO updateDto) {
        return clientPersistence.findById(id)
                .map(existing -> {
                    clientMapper.updateEntity(existing, updateDto);
                    Client updated = clientPersistence.save(existing);
                    return clientMapper.toDto(updated);
                });
    }

    @Override
    public void delete(Long id) {
        clientPersistence.delete(id);
    }

    @Override
    public List<ClientDTO> getByConseiller(Long conseillerId) {
        return clientPersistence.findByConseillerId(conseillerId)
                .stream()
                .map(clientMapper::toDto)
                .toList();
    }
}
