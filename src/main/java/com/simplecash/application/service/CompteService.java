package com.simplecash.application.service;

import com.simplecash.application.port.in.CompteUseCase;
import com.simplecash.application.port.out.ClientPersistencePort;
import com.simplecash.application.port.out.ComptePersistencePort;
import com.simplecash.domain.model.Client;
import com.simplecash.domain.model.Compte;
import com.simplecash.dto.CompteCreateDTO;
import com.simplecash.dto.CompteDTO;
import com.simplecash.dto.CompteUpdateDTO;
import com.simplecash.dto.CompteOperationDTO;
import com.simplecash.mapper.CompteMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class CompteService implements CompteUseCase {

    private final ComptePersistencePort comptePersistence;
    private final ClientPersistencePort clientPersistence;
    private final CompteMapper compteMapper;

    @Override
    public CompteDTO create(Long clientId, CompteCreateDTO dto) {
        Client client = clientPersistence.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client introuvable pour id " + clientId));

        Compte compte = compteMapper.toEntity(dto);

        if (compte.getDateOuverture() == null) {
            compte.setDateOuverture(LocalDate.now());
        }
        if (compte.getSolde() == null) {
            compte.setSolde(BigDecimal.ZERO);
        }

        compte.setClient(client);

        Compte saved = comptePersistence.save(compte);
        return compteMapper.toDto(saved);
    }

    @Override
    public Optional<CompteDTO> getById(Long id) {
        return comptePersistence.findById(id)
                .map(compteMapper::toDto);
    }

    @Override
    public List<CompteDTO> getByClient(Long clientId) {
        return comptePersistence.findByClientId(clientId)
                .stream()
                .map(compteMapper::toDto)
                .toList();
    }

    @Override
    public Optional<CompteDTO> update(Long id, CompteUpdateDTO dto) {
        return comptePersistence.findById(id)
                .map(existing -> {
                    compteMapper.updateEntity(existing, dto);
                    Compte updated = comptePersistence.save(existing);
                    return compteMapper.toDto(updated);
                });
    }

    @Override
    public void delete(Long id) {
        comptePersistence.delete(id);
    }

    @Override
    public CompteDTO credit(Long compteId, BigDecimal montant) {
        if (montant == null || montant.signum() <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }

        Compte compte = comptePersistence.findById(compteId)
                .orElseThrow(() -> new RuntimeException("Compte introuvable avec id " + compteId));

        compte.setSolde(compte.getSolde().add(montant));
        comptePersistence.save(compte);

        return compteMapper.toDto(compte);
    }

    @Override
    public CompteDTO debit(Long compteId, BigDecimal montant) {
        if (montant == null || montant.signum() <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }

        Compte compte = comptePersistence.findById(compteId)
                .orElseThrow(() -> new RuntimeException("Compte introuvable avec id " + compteId));

        if (compte.getSolde().compareTo(montant) < 0) {
            throw new RuntimeException("Solde insuffisant");
        }

        compte.setSolde(compte.getSolde().subtract(montant));
        comptePersistence.save(compte);

        return compteMapper.toDto(compte);
    }

    @Override
    public List<CompteOperationDTO> getOperations(Long compteId) {
        return List.of();
    }
}
