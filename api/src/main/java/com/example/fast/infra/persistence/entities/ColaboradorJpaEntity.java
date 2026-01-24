package com.example.fast.infra.persistence.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_colaborador")
public class ColaboradorJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;


    public ColaboradorJpaEntity(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public ColaboradorJpaEntity() {

    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
