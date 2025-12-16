package com.simplecash.adapters.out.persistence.mapper;

import com.simplecash.adapters.out.persistence.entity.GerantJpaEntity;
import com.simplecash.domain.model.Gerant;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GerantJpaToDomainMapper {
    Gerant toDomain(GerantJpaEntity entity);
    GerantJpaEntity toEntity(Gerant domain);
}
