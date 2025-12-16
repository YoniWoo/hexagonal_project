package com.simplecash.adapters.out.persistence.mapper;

import com.simplecash.adapters.out.persistence.entity.ConseillerJpaEntity;
import com.simplecash.domain.model.Conseiller;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ConseillerJpaToDomainMapper {
    @Mapping(target = "agence", ignore = true)
    Conseiller toDomain(ConseillerJpaEntity entity);
    
    @Mapping(target = "agence", ignore = true)
    ConseillerJpaEntity toEntity(Conseiller domain);
}
