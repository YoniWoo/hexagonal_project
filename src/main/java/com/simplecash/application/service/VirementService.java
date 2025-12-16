package com.simplecash.application.service;

import com.simplecash.application.port.in.VirementUseCase;
import com.simplecash.application.port.out.ComptePersistencePort;
import com.simplecash.domain.model.Compte;
import com.simplecash.dto.CompteDTO;
import com.simplecash.dto.VirementDTO;
import com.simplecash.dto.VirementResultDTO;
import com.simplecash.mapper.CompteMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional
@RequiredArgsConstructor
public class VirementService implements VirementUseCase {

    private final ComptePersistencePort comptePersistence;
    private final CompteMapper compteMapper;

    @Override
    public VirementResultDTO virement(VirementDTO request) {
        Long sourceId = request.compteSourceId();
        Long destId = request.compteDestinationId();
        BigDecimal montant = request.montant();

        if (sourceId == null || destId == null) {
            throw new IllegalArgumentException("Les comptes source et destination sont obligatoires");
        }

        if (sourceId.equals(destId)) {
            throw new IllegalArgumentException("Les comptes source et destination doivent être différents");
        }

        if (montant == null || montant.signum() <= 0) {
            throw new IllegalArgumentException("Le montant du virement doit être strictement positif");
        }

        Compte source = comptePersistence.findById(sourceId)
                .orElseThrow(() -> new RuntimeException("Compte source introuvable avec id " + sourceId));

        Compte destination = comptePersistence.findById(destId)
                .orElseThrow(() -> new RuntimeException("Compte destination introuvable avec id " + destId));

        if (source.getSolde().compareTo(montant) < 0) {
            throw new RuntimeException("Solde insuffisant sur le compte source");
        }

        source.setSolde(source.getSolde().subtract(montant));
        destination.setSolde(destination.getSolde().add(montant));

        comptePersistence.save(source);
        comptePersistence.save(destination);

        CompteDTO sourceDto = compteMapper.toDto(source);
        CompteDTO destDto = compteMapper.toDto(destination);

        return new VirementResultDTO(sourceDto, destDto);
    }
}
