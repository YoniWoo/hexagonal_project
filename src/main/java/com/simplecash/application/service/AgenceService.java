package com.simplecash.application.service;

import com.simplecash.application.port.in.AgenceUseCase;
import com.simplecash.application.port.out.AgencePersistencePort;
import com.simplecash.domain.model.Agence;
import com.simplecash.domain.model.Gerant;
import com.simplecash.dto.AgenceCreateDTO;
import com.simplecash.dto.AgenceDTO;
import com.simplecash.dto.AgenceUpdateDTO;
import com.simplecash.mapper.AgenceMapper;
import com.simplecash.application.port.out.GerantPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class AgenceService implements AgenceUseCase {

    private final AgencePersistencePort agencePersistence;
    private final GerantPersistencePort gerantPersistence;
    private final AgenceMapper agenceMapper;

    @Override
    public List<AgenceDTO> getAll() {
        return agencePersistence.findAll()
                .stream()
                .map(agenceMapper::toDto)
                .toList();
    }

    @Override
    public AgenceDTO create(AgenceCreateDTO createDto) {
        Agence agence = agenceMapper.toEntity(createDto);

        // Gerant linking est optionnel et géré par d'autres services

        Agence saved = agencePersistence.save(agence);
        return agenceMapper.toDto(saved);
    }

    @Override
    public Optional<AgenceDTO> getById(String id) {
        return agencePersistence.findById(id)
                .map(agenceMapper::toDto);
    }

    @Override
    public Optional<AgenceDTO> update(String id, AgenceUpdateDTO updateDto) {
        return agencePersistence.findById(id)
                .map(existing -> {
                    agenceMapper.updateEntity(existing, updateDto);
                    Agence updated = agencePersistence.save(existing);
                    return agenceMapper.toDto(updated);
                });
    }

    @Override
    public void delete(String id) {
        agencePersistence.delete(id);
    }
}
