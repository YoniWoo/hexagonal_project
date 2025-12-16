package com.simplecash.mapper;

import com.simplecash.dto.ConseillerCreateDTO;
import com.simplecash.dto.ConseillerDTO;
import com.simplecash.dto.ConseillerUpdateDTO;
import com.simplecash.domain.model.Agence;
import com.simplecash.domain.model.Conseiller;
import org.springframework.stereotype.Component;

@Component
public class ConseillerMapper {

    // Domain -> DTO
    public ConseillerDTO toDto(Conseiller conseiller) {
        String agenceId = conseiller.getAgence() != null
                ? String.valueOf(conseiller.getAgence().getId())
                : null;

        return new ConseillerDTO(
                conseiller.getId(),
                conseiller.getNom(),
                conseiller.getPrenom(),
                agenceId
        );
    }

    // CreateDto -> Domain model (sans agence)
    public Conseiller toEntity(ConseillerCreateDTO dto) {
        return Conseiller.builder()
                .nom(dto.nom())
                .prenom(dto.prenom())
                .build();
    }

    // UpdateDto -> applique sur une entité existante
    public void updateEntity(Conseiller entity, ConseillerUpdateDTO dto) {
        if (dto.nom() != null) {
            entity.setNom(dto.nom());
        }
        if (dto.prenom() != null) {
            entity.setPrenom(dto.prenom());
        }
    }

    public void setAgence(Conseiller conseiller, Agence agence) {
        conseiller.setAgence(agence);
    }
}
