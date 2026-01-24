package com.example.fast.infra.persistence.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_workshop")
public class WorkshopJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private LocalDateTime dataRealizacao;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    public WorkshopJpaEntity() {}

    public WorkshopJpaEntity(Long id, String nome, LocalDateTime dataRealizacao, String descricao) {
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
