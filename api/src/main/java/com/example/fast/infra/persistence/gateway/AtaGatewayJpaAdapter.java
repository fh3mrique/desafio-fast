package com.example.fast.infra.persistence.gateway;

import com.example.fast.api.mapper.AtaMapper;
import com.example.fast.domain.entities.Ata;
import com.example.fast.domain.gateway.AtaGateway;
import com.example.fast.infra.persistence.entities.AtaJpaEntity;

import com.example.fast.infra.persistence.repositories.AtaJpaRepository;
import com.example.fast.infra.persistence.repositories.ColaboradorJpaRepository;
import com.example.fast.infra.persistence.repositories.WorkshopJpaRepository;
import org.springframework.stereotype.Component;

import java.util.HashSet;

@Component
public class AtaGatewayJpaAdapter implements AtaGateway {

    private final AtaJpaRepository ataRepo;
    private final WorkshopJpaRepository workshopRepo;
    private final ColaboradorJpaRepository colaboradorRepo;

    public AtaGatewayJpaAdapter(AtaJpaRepository ataRepo, WorkshopJpaRepository workshopRepo, ColaboradorJpaRepository colaboradorRepo) {
        this.ataRepo = ataRepo;
        this.workshopRepo = workshopRepo;
        this.colaboradorRepo = colaboradorRepo;
    }

    @Override
    public Ata cadastrar(Ata ata) {
        var workshopJpa = workshopRepo.findById(ata.getWorkshop().getId())
                .orElseThrow(() -> new RuntimeException("Workshop não encontrado (persistência): " + ata.getWorkshop().getId()));

        var entity = new AtaJpaEntity(null, workshopJpa);

        if (ata.getColaboradores() != null && !ata.getColaboradores().isEmpty()) {
            var ids = ata.getColaboradores().stream().map(c -> c.getId()).toList();
            entity.setColaboradores(new HashSet<>(colaboradorRepo.findAllById(ids)));
        }

        var saved = ataRepo.save(entity);
        return AtaMapper.toDomain(saved);
    }
}
