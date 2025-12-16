package com.simplecash.adapters.out.persistence.repository;

import com.simplecash.adapters.out.persistence.entity.ConseillerJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConseillerJpaRepository extends JpaRepository<ConseillerJpaEntity, Long> {
    List<ConseillerJpaEntity> findByAgenceId(String agenceId);
}

