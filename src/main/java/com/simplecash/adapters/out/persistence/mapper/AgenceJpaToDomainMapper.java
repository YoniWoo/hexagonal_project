package com.simplecash.adapters.out.persistence.mapper;

import com.simplecash.adapters.out.persistence.entity.AgenceJpaEntity;
import com.simplecash.domain.model.Agence;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AgenceJpaToDomainMapper {
    @Mapping(target = "conseillers", ignore = true)
    @Mapping(target = "gerant", ignore = true)
    Agence toDomain(AgenceJpaEntity entity);
    
    @Mapping(target = "conseillers", ignore = true)
    @Mapping(target = "gerant", ignore = true)
    AgenceJpaEntity toEntity(Agence domain);
}
