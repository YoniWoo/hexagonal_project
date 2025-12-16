package com.simplecash.adapters.out.persistence.repository;

import com.simplecash.adapters.out.persistence.entity.GerantJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GerantJpaRepository extends JpaRepository<GerantJpaEntity, Long> {
}
