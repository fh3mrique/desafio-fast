package com.example.fast.api.mapper;

import com.example.fast.domain.entities.Colaborador;
import com.example.fast.infra.persistence.entities.ColaboradorJpaEntity;

public class ColaboradorMapper {

    public static ColaboradorJpaEntity toJpa(Colaborador c) {
        return new ColaboradorJpaEntity(c.getId(), c.getNome());
    }

    public static Colaborador toDomain(ColaboradorJpaEntity c) {
        return new Colaborador(c.getId(), c.getNome());
    }
}
