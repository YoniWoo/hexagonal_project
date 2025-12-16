package com.simplecash.adapters.out.persistence.mapper;

import com.simplecash.adapters.out.persistence.entity.ClientJpaEntity;
import com.simplecash.domain.model.Client;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ClientJpaToDomainMapper {
    @Mapping(target = "conseiller", ignore = true)
    @Mapping(target = "comptes", ignore = true)
    Client toDomain(ClientJpaEntity entity);
    
    @Mapping(target = "conseiller", ignore = true)
    @Mapping(target = "comptes", ignore = true)
    ClientJpaEntity toEntity(Client domain);
    
    void updateEntity(ClientJpaEntity entity, @MappingTarget ClientJpaEntity target);
}
