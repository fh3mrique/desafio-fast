package com.example.fast.service;

import com.example.fast.api.dtos.CreateWorkshopRequest;
import com.example.fast.api.dtos.WorkshopResponse;
import com.example.fast.domain.entities.Workshop;
import com.example.fast.domain.gateway.WorkshopGateway;
import org.springframework.stereotype.Service;

@Service
public class WorkshopService {

    private final WorkshopGateway workshopGateway;

    public WorkshopService(WorkshopGateway workshopGateway) {
        this.workshopGateway = workshopGateway;
    }

    public WorkshopResponse create(CreateWorkshopRequest request) {
        Workshop workshop = new Workshop(
                null,
                request.getNome(),
                request.getDataRealizacao(),
                request.getDescricao()
        );

        Workshop created = workshopGateway.cadastrar(workshop);
        return WorkshopResponse.fromDomain(created);
    }
}
