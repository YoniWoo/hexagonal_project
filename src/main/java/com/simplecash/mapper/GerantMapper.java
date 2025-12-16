package com.simplecash.mapper;

import com.simplecash.dto.GerantCreateDTO;
import com.simplecash.dto.GerantDTO;
import com.simplecash.dto.GerantUpdateDTO;
import com.simplecash.domain.model.Gerant;
import org.springframework.stereotype.Component;

@Component
public class GerantMapper {

    // Domain -> DTO
    public GerantDTO toDto(Gerant gerant) {
        return new GerantDTO(
                gerant.getId(),
                gerant.getNom(),
                gerant.getPrenom(),
                gerant.getEmail()
        );
    }

    // CreateDto -> Domain model
    public Gerant toEntity(GerantCreateDTO dto) {
        return Gerant.builder()
                .nom(dto.nom())
                .prenom(dto.prenom())
                .build();
    }

    // UpdateDto -> applique sur une entité existante
    public void updateEntity(Gerant entity, GerantUpdateDTO dto) {
        if (dto.nom() != null) {
            entity.setNom(dto.nom());
        }
        if (dto.prenom() != null) {
            entity.setPrenom(dto.prenom());
        }
    }
}
