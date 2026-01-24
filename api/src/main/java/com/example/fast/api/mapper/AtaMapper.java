package com.example.fast.api.mapper;


import com.example.fast.api.mapper.ColaboradorMapper;
import com.example.fast.api.mapper.WorkshopMapper;
import com.example.fast.domain.entities.Ata;
import com.example.fast.infra.persistence.entities.AtaJpaEntity;

public class AtaMapper {

    public static Ata toDomain(AtaJpaEntity e) {
        var workshop = WorkshopMapper.toDomain(e.getWorkshop());
        var colaboradores = e.getColaboradores().stream().map(ColaboradorMapper::toDomain).toList();
        return new Ata(e.getId(), workshop, colaboradores);
    }
}
