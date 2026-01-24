package com.example.fast.api.mapper;

import com.example.fast.domain.entities.Workshop;
import com.example.fast.infra.persistence.entities.WorkshopJpaEntity;

public class WorkshopMapper {

    public static WorkshopJpaEntity toJpa(Workshop w) {
        return new WorkshopJpaEntity(w.getId(), w.getNome(), w.getDataRealizacao(), w.getDescricao());
    }

    public static Workshop toDomain(WorkshopJpaEntity e) {
        return new Workshop(e.getId(), e.getNome(), e.getDataRealizacao(), e.getDescricao());
    }
}
