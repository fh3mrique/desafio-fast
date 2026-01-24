package com.example.fast.infra.persistence.repositories;

import com.example.fast.infra.persistence.entities.ColaboradorJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ColaboradorJpaRepository extends JpaRepository<ColaboradorJpaEntity, Long> {

}
