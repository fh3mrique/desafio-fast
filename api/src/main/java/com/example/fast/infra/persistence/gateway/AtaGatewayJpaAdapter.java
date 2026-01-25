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
import java.util.List;

@Component
public class AtaGatewayJpaAdapter implements AtaGateway {

    private final AtaJpaRepository ataRepo;
    private final WorkshopJpaRepository workshopRepo;
    private final ColaboradorJpaRepository colaboradorRepo;
    private final AtaJpaRepository ataJpaRepository;

    public AtaGatewayJpaAdapter(AtaJpaRepository ataRepo, WorkshopJpaRepository workshopRepo, ColaboradorJpaRepository colaboradorRepo, AtaJpaRepository ataJpaRepository) {
        this.ataRepo = ataRepo;
        this.workshopRepo = workshopRepo;
        this.colaboradorRepo = colaboradorRepo;
        this.ataJpaRepository = ataJpaRepository;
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


    @Override
    public Ata addColaborador(Long workshopId, Long ataId, Long colaboradorId) {
        var ata = ataRepo.findById(ataId)
                .orElseThrow(() -> new RuntimeException("Ata não encontrada: " + ataId));

        if (!ata.getWorkshop().getId().equals(workshopId)) {
            throw new RuntimeException("Ata " + ataId + " não pertence ao Workshop " + workshopId);
        }

        var colaborador = colaboradorRepo.findById(colaboradorId)
                .orElseThrow(() -> new RuntimeException("Colaborador não encontrado: " + colaboradorId));

        ata.getColaboradores().add(colaborador);

        var saved = ataRepo.save(ata);
        return AtaMapper.toDomain(saved);
    }


    @Override
    public Ata removeColaborador(Long ataId, Long colaboradorId) {
        var ata = ataRepo.findById(ataId)
                .orElseThrow(() -> new RuntimeException("Ata não encontrada: " + ataId));

        boolean removed = ata.getColaboradores().removeIf(c -> c.getId().equals(colaboradorId));

        if (!removed) {
            throw new RuntimeException("Colaborador " + colaboradorId + " não está na Ata " + ataId);
        }

        var saved = ataRepo.save(ata);
        return AtaMapper.toDomain(saved);
    }



    @Override
    public List<Ata> findAll() {
        return ataJpaRepository.findAllComWorkshopEColaboradores()
                .stream()
                .map(AtaMapper::toDomain)
                .toList();
    }

}
