package com.example.fast.api.dtos;

import java.time.LocalDateTime;

public class CreateWorkshopRequest {

    private String nome;
    private LocalDateTime dataRealizacao;
    private String descricao;

    public String getNome() { return nome; }
    public LocalDateTime getDataRealizacao() { return dataRealizacao; }
    public String getDescricao() { return descricao; }

    public void setNome(String nome) { this.nome = nome; }
    public void setDataRealizacao(LocalDateTime dataRealizacao) { this.dataRealizacao = dataRealizacao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
}
