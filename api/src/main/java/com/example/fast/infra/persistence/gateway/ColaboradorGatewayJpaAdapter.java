package com.example.fast.infra.persistence.gateway;

import com.example.fast.api.mapper.ColaboradorMapper;
import com.example.fast.domain.entities.Colaborador;
import com.example.fast.domain.gateway.ColaboradorGateway;
import com.example.fast.infra.persistence.repositories.ColaboradorJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class ColaboradorGatewayJpaAdapter implements ColaboradorGateway {

    private final ColaboradorJpaRepository repo;

    public ColaboradorGatewayJpaAdapter(ColaboradorJpaRepository repo) {
        this.repo = repo;
    }

    @Override
    public Colaborador cadastrar(Colaborador colaborador) {
        var salvo = repo.save(ColaboradorMapper.toJpa(colaborador));
        return ColaboradorMapper.toDomain(salvo);
    }
}
