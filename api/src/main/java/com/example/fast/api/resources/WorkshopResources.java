package com.example.fast.api.resources;

import com.example.fast.api.dtos.AddColaboradorAtaRequest;
import com.example.fast.api.dtos.AtaResponse;
import com.example.fast.api.dtos.CreateWorkshopRequest;
import com.example.fast.api.dtos.WorkshopResponse;
import com.example.fast.service.AtaService;
import com.example.fast.service.WorkshopService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("api/workshops")
public class WorkshopResources {

    private final WorkshopService workshopService;
    private final AtaService ataService;

    public WorkshopResources(WorkshopService workshopService, AtaService ataService) {
        this.workshopService = workshopService;
        this.ataService = ataService;
    }

    @PostMapping
    public ResponseEntity<WorkshopResponse> create(@RequestBody CreateWorkshopRequest request) {
        WorkshopResponse created = workshopService.create(request);
        URI location = URI.create("/api/workshops/" + created.getId());
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{workshopId}/atas/{ataId}")
    public ResponseEntity<AtaResponse> adicionarColaboradorNaAta(
            @PathVariable Long workshopId,
            @PathVariable Long ataId,
            @RequestBody AddColaboradorAtaRequest request
    ) {
        AtaResponse updated = ataService.addColaborador(workshopId, ataId, request.getIdColaborador());
        return ResponseEntity.ok(updated);
    }
}
