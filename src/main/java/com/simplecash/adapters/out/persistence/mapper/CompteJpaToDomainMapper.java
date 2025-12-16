package com.simplecash.adapters.out.persistence.mapper;

import com.simplecash.adapters.out.persistence.entity.CompteJpaEntity;
import com.simplecash.domain.model.Compte;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CompteJpaToDomainMapper {
    Compte toDomain(CompteJpaEntity entity);
    CompteJpaEntity toEntity(Compte domain);
}
