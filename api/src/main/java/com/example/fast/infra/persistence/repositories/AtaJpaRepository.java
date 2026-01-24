package com.example.fast.infra.persistence.repositories;

import com.example.fast.infra.persistence.entities.AtaJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AtaJpaRepository extends JpaRepository<AtaJpaEntity, Long> {
}