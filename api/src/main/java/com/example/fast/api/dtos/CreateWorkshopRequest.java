package com.example.fast.api.dtos;

import java.time.LocalDateTime;

public class CreateWorkshopRequest {

    private String name;

    private LocalDateTime dataRealizacao;

    private String description;

    public CreateWorkshopRequest() {}

    public String getName() { return name; }
    public LocalDateTime getDataRealizacao() { return dataRealizacao; }
    public String getDescription() { return description; }

    public void setName(String name) { this.name = name; }
    public void setDataRealizacao(LocalDateTime dataRealizacao) { this.dataRealizacao = dataRealizacao; }
    public void setDescription(String description) { this.description = description; }
}
