package com.example.fast.infra.persistence.gateway;

import com.example.fast.api.mapper.ColaboradorMapper;
import com.example.fast.domain.entities.Colaborador;
import com.example.fast.domain.gateway.ColaboradorGateway;
import com.example.fast.infra.persistence.repositories.ColaboradorJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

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

    @Override
    public List<Colaborador> buscarPorIds(List<Long> ids) {
        return repo.findAllById(ids).stream().map(ColaboradorMapper::toDomain).toList();
    }
}
