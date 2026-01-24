package com.example.fast.service;

import com.example.fast.api.dtos.AtaResponse;
import com.example.fast.api.dtos.ColaboradorResponse;
import com.example.fast.api.dtos.CreateAtaRequest;
import com.example.fast.api.dtos.WorkshopResponse;
import com.example.fast.domain.entities.Ata;
import com.example.fast.domain.entities.Colaborador;
import com.example.fast.domain.entities.Workshop;
import com.example.fast.domain.gateway.AtaGateway;
import com.example.fast.domain.gateway.ColaboradorGateway;
import com.example.fast.domain.gateway.WorkshopGateway;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class AtaService {

    private final AtaGateway ataGateway;
    private final WorkshopGateway workshopGateway;
    private final ColaboradorGateway colaboradorGateway;

    public AtaService(AtaGateway ataGateway, WorkshopGateway workshopGateway, ColaboradorGateway colaboradorGateway) {
        this.ataGateway = ataGateway;
        this.workshopGateway = workshopGateway;
        this.colaboradorGateway = colaboradorGateway;
    }

    public AtaResponse create(CreateAtaRequest request) {
        Workshop workshop = workshopGateway.buscarPorId(request.getIdWorkshop())
                .orElseThrow(() -> new RuntimeException("Workshop não encontrado: " + request.getIdWorkshop()));

        List<Long> ids = request.getIdsColaboradores() == null ? Collections.emptyList() : request.getIdsColaboradores();
        List<Colaborador> colaboradores = ids.isEmpty() ? Collections.emptyList() : colaboradorGateway.buscarPorIds(ids);

        Ata ata = new Ata(null, workshop, colaboradores);
        Ata created = ataGateway.cadastrar(ata);

        return new AtaResponse(
                created.getId(),
                WorkshopResponse.fromDomain(created.getWorkshop()),
                created.getColaboradores().stream().map(ColaboradorResponse::from).toList()
        );
    }
}
