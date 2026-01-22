package com.example.fast.api.resources;

import com.example.fast.api.dtos.CreateWorkshopRequest;
import com.example.fast.api.dtos.WorkshopResponse;
import com.example.fast.service.WorkshopService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("api/workshops")
public class WorkshopResources {

    private final WorkshopService workshopService;

    public WorkshopResources(WorkshopService workshopService) {
        this.workshopService = workshopService;
    }


    @PostMapping
    public ResponseEntity<WorkshopResponse> create(@RequestBody CreateWorkshopRequest request) {
        WorkshopResponse created = workshopService.create(request);
        URI location = URI.create("/api/workshops/" + created.getId());
        return ResponseEntity.created(location).body(created);
    }

}
