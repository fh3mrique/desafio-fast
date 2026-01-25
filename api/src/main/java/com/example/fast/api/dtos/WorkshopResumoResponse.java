package com.example.fast.api.dtos;

import java.time.LocalDateTime;

public class WorkshopResumoResponse {
    private Long id;
    private String nome;
    private LocalDateTime dataRealizacao;
    private String descricao;

    public WorkshopResumoResponse(Long id, String nome, LocalDateTime dataRealizacao, String descricao) {
        this.id = id;
        this.nome = nome;
        this.dataRealizacao = dataRealizacao;
        this.descricao = descricao;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public LocalDateTime getDataRealizacao() { return dataRealizacao; }
    public String getDescricao() { return descricao; }
}
