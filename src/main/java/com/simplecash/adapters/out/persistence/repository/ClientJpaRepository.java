package com.simplecash.adapters.out.persistence.repository;

import com.simplecash.adapters.out.persistence.entity.ClientJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClientJpaRepository extends JpaRepository<ClientJpaEntity, Long> {
    List<ClientJpaEntity> findByConseillerId(Long conseillerId);
}
