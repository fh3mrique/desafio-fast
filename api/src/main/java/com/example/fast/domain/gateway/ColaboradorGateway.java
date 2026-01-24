package com.example.fast.domain.gateway;

import com.example.fast.domain.entities.Colaborador;

import java.util.List;

public interface ColaboradorGateway {

    Colaborador cadastrar(Colaborador colaborador);

    List<Colaborador> buscarPorIds(List<Long> ids);
}
