package com.example.fast.infra.persistence.repositories;

import com.example.fast.infra.persistence.entities.WorkshopJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkshopJpaRepository extends JpaRepository<WorkshopJpaEntity, Long> {
}
