package es.metroideus.incident_service.service;

import es.metroideus.incident_service.dto.request.IncidentRequestDTO;
import es.metroideus.incident_service.dto.response.IncidentResponseDTO;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IIncidentService {
    List<IncidentResponseDTO> findAll(final Pageable pageable);

    void createIncident(IncidentRequestDTO incident);

    void updateIncident(Long id, IncidentRequestDTO incident);

    void deleteIncident(Long id);
}
