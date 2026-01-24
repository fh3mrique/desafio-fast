package com.example.fast.api.dtos;

import com.example.fast.domain.entities.Colaborador;

public class ColaboradorResponse {
    private Long id;
    private String nome;

    public ColaboradorResponse(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }

    public static ColaboradorResponse from(Colaborador c) {
        return new ColaboradorResponse(c.getId(), c.getNome());
    }
}