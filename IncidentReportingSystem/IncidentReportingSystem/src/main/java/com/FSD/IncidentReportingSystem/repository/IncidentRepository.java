
package com.FSD.IncidentReportingSystem.repository;

import com.FSD.IncidentReportingSystem.model.Incident;

import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface IncidentRepository extends MongoRepository<Incident, String> {

    List<Incident> findByStatus(String status);

    List<Incident> findByPriority(String priority);

    List<Incident> findByReporterId(String reporterId);

    List<Incident> findByAssignedResolverId(String resolverId);
}
