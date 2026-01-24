package com.example.fast.api.dtos;

import com.example.fast.domain.entities.Workshop;
import java.time.LocalDateTime;

public class WorkshopResponse {
    private Long id;
    private String nome;
    private LocalDateTime dataRealizacao;
    private String descricao;

    public WorkshopResponse(Long id, String nome, LocalDateTime dataRealizacao, String descricao) {
        this.id = id;
        this.nome = nome;
        this.dataRealizacao = dataRealizacao;
        this.descricao = descricao;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public LocalDateTime getDataRealizacao() { return dataRealizacao; }
    public String getDescricao() { return descricao; }

    public static WorkshopResponse fromDomain(Workshop w) {
        return new WorkshopResponse(w.getId(), w.getNome(), w.getDataRealizacao(), w.getDescricao());
    }
}
