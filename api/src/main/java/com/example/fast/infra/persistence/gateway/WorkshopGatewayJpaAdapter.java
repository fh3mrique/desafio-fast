package com.example.fast.infra.persistence.gateway;

import com.example.fast.api.mapper.WorkshopMapper;
import com.example.fast.domain.entities.Workshop;
import com.example.fast.domain.gateway.WorkshopGateway;
import com.example.fast.infra.persistence.repositories.WorkshopJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class WorkshopGatewayJpaAdapter implements WorkshopGateway {

    private final WorkshopJpaRepository repo;

    public WorkshopGatewayJpaAdapter(WorkshopJpaRepository repo) {
        this.repo = repo;
    }

    @Override
    public Workshop cadastrar(Workshop workshop) {
        var salvo = repo.save(WorkshopMapper.toJpa(workshop));
        return WorkshopMapper.toDomain(salvo);
    }
}
