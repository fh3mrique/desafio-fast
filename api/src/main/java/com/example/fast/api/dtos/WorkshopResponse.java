package com.example.fast.api.dtos;

import java.time.LocalDateTime;

public class WorkshopResponse {

    private Long id;
    private String name;
    private LocalDateTime dataRealizacao;
    private String description;

    public WorkshopResponse() {}

    public WorkshopResponse(Long id, String name, LocalDateTime dataRealizacao, String description) {
        this.id = id;
        this.name = name;
        this.dataRealizacao = dataRealizacao;
        this.description = description;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public LocalDateTime getDataRealizacao() { return dataRealizacao; }
    public String getDescription() { return description; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDataRealizacao(LocalDateTime dataRealizacao) { this.dataRealizacao = dataRealizacao; }
    public void setDescription(String description) { this.description = description; }
}
