package com.FSD.IncidentReportingSystem.controller;

import com.FSD.IncidentReportingSystem.model.Incident;
import com.FSD.IncidentReportingSystem.service.IncidentService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    // Create incident
    @PostMapping
    public Incident createIncident(@RequestBody Incident incident) {
        return incidentService.createIncident(incident);
    }

    // Get all incidents
    @GetMapping
    public List<Incident> getAllIncidents() {
        return incidentService.getAllIncidents();
    }

    // Get incident by ID
    @GetMapping("/{id}")
    public Incident getIncidentById(@PathVariable String id) {
        return incidentService.getIncidentById(id);
    }

    // Update incident
    @PutMapping("/{id}")
    public Incident updateIncident(
            @PathVariable String id,
            @RequestBody Incident incident) {
        return incidentService.updateIncident(id, incident);
    }

    // Delete incident
    @DeleteMapping("/{id}")
    public String deleteIncident(@PathVariable String id) {
        incidentService.deleteIncident(id);
        return "Incident deleted successfully";
    }
}


