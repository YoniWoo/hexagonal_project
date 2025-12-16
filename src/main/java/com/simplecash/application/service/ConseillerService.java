package com.simplecash.application.service;

import com.simplecash.application.port.in.ConseillerUseCase;
import com.simplecash.application.port.out.ConseillerPersistencePort;
import com.simplecash.application.port.out.AgencePersistencePort;
import com.simplecash.domain.model.Conseiller;
import com.simplecash.domain.model.Agence;
import com.simplecash.dto.ConseillerCreateDTO;
import com.simplecash.dto.ConseillerDTO;
import com.simplecash.dto.ConseillerUpdateDTO;
import com.simplecash.mapper.ConseillerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class ConseillerService implements ConseillerUseCase {

    private final ConseillerPersistencePort conseillerPersistence;
    private final AgencePersistencePort agencePersistence;
    private final ConseillerMapper conseillerMapper;

    @Override
    public List<ConseillerDTO> getAll() {
        return conseillerPersistence.findAll()
                .stream()
                .map(conseillerMapper::toDto)
                .toList();
    }

    @Override
    public ConseillerDTO create(ConseillerCreateDTO createDto) {
        Conseiller conseiller = conseillerMapper.toEntity(createDto);

        if (createDto.agenceId() != null) {
            Agence agence = agencePersistence.findById(createDto.agenceId())
                    .orElseThrow(() -> new RuntimeException("Agence introuvable pour id " + createDto.agenceId()));
            conseiller.setAgence(agence);
        }

        Conseiller saved = conseillerPersistence.save(conseiller);
        return conseillerMapper.toDto(saved);
    }

    @Override
    public Optional<ConseillerDTO> getById(Long id) {
        return conseillerPersistence.findById(id)
                .map(conseillerMapper::toDto);
    }

    @Override
    public Optional<ConseillerDTO> update(Long id, ConseillerUpdateDTO updateDto) {
        return conseillerPersistence.findById(id)
                .map(existing -> {
                    conseillerMapper.updateEntity(existing, updateDto);
                    Conseiller updated = conseillerPersistence.save(existing);
                    return conseillerMapper.toDto(updated);
                });
    }

    @Override
    public void delete(Long id) {
        conseillerPersistence.delete(id);
    }

    @Override
    public List<ConseillerDTO> getByAgence(String agenceId) {
        return conseillerPersistence.findByAgenceId(agenceId)
                .stream()
                .map(conseillerMapper::toDto)
                .toList();
    }
}
