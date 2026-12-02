
package com.FSD.IncidentReportingSystem.service;

import com.FSD.IncidentReportingSystem.model.Incident;
import com.FSD.IncidentReportingSystem.repository.IncidentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;

    public IncidentService(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    // Create a new incident
    public Incident createIncident(Incident incident) {
        incident.setStatus("OPEN");

        LocalDateTime now = LocalDateTime.now();
        incident.setCreatedAt(now);
        incident.setUpdatedAt(now);

        return incidentRepository.save(incident);
    }

    // Get all incidents
    public List<Incident> getAllIncidents() {
        return incidentRepository.findAll();
    }

    // Get incident by ID
    public Incident getIncidentById(String id) {
        return incidentRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Incident not found: " + id));
    }

    // Update incident
    public Incident updateIncident(String id, Incident updatedIncident) {
        Incident existingIncident = getIncidentById(id);

        existingIncident.setTitle(updatedIncident.getTitle());
        existingIncident.setDescription(updatedIncident.getDescription());
        existingIncident.setPriority(updatedIncident.getPriority());
        existingIncident.setUpdatedAt(LocalDateTime.now());

        return incidentRepository.save(existingIncident);
    }

    // Delete incident
    public void deleteIncident(String id) {
        Incident existingIncident = getIncidentById(id);
        incidentRepository.delete(existingIncident);
    }
}

