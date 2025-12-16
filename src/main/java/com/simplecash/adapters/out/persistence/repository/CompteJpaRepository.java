package com.simplecash.adapters.out.persistence.repository;

import com.simplecash.adapters.out.persistence.entity.CompteJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompteJpaRepository extends JpaRepository<CompteJpaEntity, Long> {
    List<CompteJpaEntity> findByClientId(Long clientId);
}
