package com.example.fast.infra.persistence.entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tb_ata")
public class AtaJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "workshop_id")
    private WorkshopJpaEntity workshop;

    @ManyToMany
    @JoinTable(
            name = "tb_ata_colaborador",
            joinColumns = @JoinColumn(name = "ata_id"),
            inverseJoinColumns = @JoinColumn(name = "colaborador_id")
    )
    private Set<ColaboradorJpaEntity> colaboradores = new HashSet<>();

    public AtaJpaEntity() {}

    public AtaJpaEntity(Long id, WorkshopJpaEntity workshop) {
        this.id = id;
        this.workshop = workshop;
    }

    public Long getId() { return id; }
    public WorkshopJpaEntity getWorkshop() { return workshop; }
    public Set<ColaboradorJpaEntity> getColaboradores() { return colaboradores; }

    public void setId(Long id) { this.id = id; }
    public void setWorkshop(WorkshopJpaEntity workshop) { this.workshop = workshop; }
    public void setColaboradores(Set<ColaboradorJpaEntity> colaboradores) { this.colaboradores = colaboradores; }
}
