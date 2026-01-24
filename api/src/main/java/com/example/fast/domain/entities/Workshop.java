package com.example.fast.domain.entities;

import java.time.LocalDateTime;

public class Workshop {

    private Long id;
    private String nome;
    private LocalDateTime dataRealizacao;
    private String descricao;

    public Workshop() {}

    public Workshop(Long id, String nome, LocalDateTime dataRealizacao, String descricao) {
        this.id = id;
        this.nome = nome;
        this.dataRealizacao = dataRealizacao;
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public LocalDateTime getDataRealizacao() {
        return dataRealizacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDataRealizacao(LocalDateTime dataRealizacao) {
        this.dataRealizacao = dataRealizacao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
