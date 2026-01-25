package com.example.fast.service;

import com.example.fast.api.dtos.*;
import com.example.fast.domain.entities.Ata;
import com.example.fast.domain.entities.Colaborador;
import com.example.fast.domain.entities.Workshop;
import com.example.fast.domain.gateway.AtaGateway;
import com.example.fast.domain.gateway.ColaboradorGateway;
import com.example.fast.domain.gateway.WorkshopGateway;
import com.example.fast.infra.persistence.repositories.AtaJpaRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AtaService {

    private final AtaGateway ataGateway;
    private final WorkshopGateway workshopGateway;
    private final ColaboradorGateway colaboradorGateway;
    private final AtaJpaRepository ataJpaRepository;

    public AtaService(AtaGateway ataGateway, WorkshopGateway workshopGateway, ColaboradorGateway colaboradorGateway, AtaJpaRepository ataJpaRepository) {
        this.ataGateway = ataGateway;
        this.workshopGateway = workshopGateway;
        this.colaboradorGateway = colaboradorGateway;
        this.ataJpaRepository = ataJpaRepository;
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


    public AtaResponse addColaborador(Long workshopId, Long ataId, Long colaboradorId) {
        Ata updated = ataGateway.addColaborador(workshopId, ataId, colaboradorId);

        return new AtaResponse(
                updated.getId(),
                WorkshopResponse.fromDomain(updated.getWorkshop()),
                updated.getColaboradores().stream().map(ColaboradorResponse::from).toList()
        );
    }

    public AtaResponse removeColaborador(Long ataId, Long colaboradorId) {
        Ata updated = ataGateway.removeColaborador(ataId, colaboradorId);

        return new AtaResponse(
                updated.getId(),
                WorkshopResponse.fromDomain(updated.getWorkshop()),
                updated.getColaboradores().stream().map(ColaboradorResponse::from).toList()
        );
    }


    public List<ColaboradorAtasResponse> listarColaboradoresComWorkshops() {

        var atas = ataJpaRepository.findAllComWorkshopEColaboradores();

        Map<Long, ColaboradorAtasResponse> agrupado = new HashMap<>();

        for (var ata : atas) {
            var w = ata.getWorkshop();

            var workshopResumo = new WorkshopResumoResponse(
                    w.getId(),
                    w.getNome(),
                    w.getDataRealizacao(),
                    w.getDescricao()
            );

            for (var c : ata.getColaboradores()) {

                ColaboradorAtasResponse dto = agrupado.computeIfAbsent(
                        c.getId(),
                        id -> new ColaboradorAtasResponse(c.getId(), c.getNome())
                );

                boolean jaTem = dto.getWorkshops().stream()
                        .anyMatch(x -> Objects.equals(x.getId(), workshopResumo.getId()));

                if (!jaTem) {
                    dto.getWorkshops().add(workshopResumo);
                }
            }
        }

        List<ColaboradorAtasResponse> resultado = new ArrayList<>(agrupado.values());
        resultado.sort(Comparator.comparing(ColaboradorAtasResponse::getNome, String.CASE_INSENSITIVE_ORDER));

        return resultado;
    }
}
