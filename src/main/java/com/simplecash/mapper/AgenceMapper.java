package com.simplecash.mapper;

import com.simplecash.dto.AgenceCreateDTO;
import com.simplecash.dto.AgenceDTO;
import com.simplecash.dto.AgenceUpdateDTO;
import com.simplecash.domain.model.Agence;
import org.springframework.stereotype.Component;

@Component
public class AgenceMapper {

    // Domain -> DTO
    public AgenceDTO toDto(Agence agence) {
        return new AgenceDTO(
                agence.getId(),
                agence.getDateCreation()
        );
    }

    // CreateDto -> Domain model
    public Agence toEntity(AgenceCreateDTO dto) {
        return Agence.builder()
                .id(dto.id())
                .nom(dto.id())  // Use id as nom since AgenceCreateDTO doesn't provide nom
                .build();
    }

    // UpdateDto -> applique sur une entité existante
    public void updateEntity(Agence entity, AgenceUpdateDTO dto) {
        // updateDTO peut être vide ou faire des mises à jour spécifiques
    }
}
