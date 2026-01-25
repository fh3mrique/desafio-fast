package com.example.fast.api.mapper;


import com.example.fast.api.dtos.AtaResponse;
import com.example.fast.api.mapper.ColaboradorMapper;
import com.example.fast.api.mapper.WorkshopMapper;
import com.example.fast.domain.entities.Ata;
import com.example.fast.infra.persistence.entities.AtaJpaEntity;

import java.util.Comparator;

public class AtaMapper {

    public static Ata toDomain(AtaJpaEntity e) {
        var workshop = WorkshopMapper.toDomain(e.getWorkshop());
        var colaboradores = e.getColaboradores().stream().map(ColaboradorMapper::toDomain).toList();
        return new Ata(e.getId(), workshop, colaboradores);
    }


    public static AtaResponse toResponse(Ata ata) {
        var workshop = WorkshopMapper.toResponse(ata.getWorkshop());

        var colaboradores = ata.getColaboradores().stream()
                .sorted(Comparator.comparing(c -> c.getNome().toLowerCase()))
                .map(ColaboradorMapper::toResponse)
                .toList();

        return new AtaResponse(ata.getId(), workshop, colaboradores);
    }
}
