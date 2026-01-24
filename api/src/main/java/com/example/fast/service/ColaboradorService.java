package com.example.fast.service;

import com.example.fast.domain.entities.Colaborador;
import com.example.fast.domain.gateway.ColaboradorGateway;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class ColaboradorService {

    private final ColaboradorGateway gateway;

    public ColaboradorService(ColaboradorGateway gateway) {
        this.gateway = gateway;
    }

    public Colaborador criar(String nome) {
        Colaborador colaborador = new Colaborador(null, nome);
        return gateway.cadastrar(colaborador);
    }
}
