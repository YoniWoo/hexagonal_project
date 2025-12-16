package com.simplecash.adapters.out.persistence.repository;

import com.simplecash.adapters.out.persistence.entity.AgenceJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgenceJpaRepository extends JpaRepository<AgenceJpaEntity, String> {
}
