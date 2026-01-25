package com.example.fast.infra.persistence.repositories;

import com.example.fast.domain.entities.Ata;
import com.example.fast.infra.persistence.entities.AtaJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AtaJpaRepository extends JpaRepository<AtaJpaEntity, Long> {

    @Query("""
    select distinct a
    from AtaJpaEntity a
    join fetch a.workshop
    join fetch a.colaboradores
""")
    List<AtaJpaEntity> findAllComWorkshopEColaboradores();
}