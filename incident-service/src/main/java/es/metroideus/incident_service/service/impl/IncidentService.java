package es.metroideus.incident_service.service.impl;

import es.metroideus.incident_service.dto.request.IncidentRequestDTO;
import es.metroideus.incident_service.dto.response.IncidentResponseDTO;
import es.metroideus.incident_service.entity.IncidentJPA;
import es.metroideus.incident_service.mapper.IncidentMapper;
import es.metroideus.incident_service.repository.IIncidentRepository;
import es.metroideus.incident_service.service.IIncidentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class IncidentService implements IIncidentService {

    public static final String REGISTERED = "REGISTERED";
    private final IIncidentRepository incidentRepository;
    private final IncidentMapper incidentMapper;

    @Override
    public List<IncidentResponseDTO> findAll(final Pageable pageable) {
        return incidentRepository.findAll(pageable).stream().map(incidentMapper::toDTO).toList();
    }

    @Override
    public void createIncident(final IncidentRequestDTO incident) {
        incidentRepository.save(incidentMapper.toJPA(incident));
    }

    @Override
    public void updateIncident(final Long id, final IncidentRequestDTO incident) {
        final Optional<IncidentJPA> entity = incidentRepository.findById(id);
        if (entity.isEmpty())
            throw new RuntimeException(id + " does not exist");

        if (!entity.get().getState().equals(REGISTERED))
            throw new RuntimeException(id + " cannot be modified");

        incidentMapper.updateIncident(incident, entity.get());
        incidentRepository.save(entity.get());

    }

    @Override
    public void deleteIncident(final Long id) {
        final Optional<IncidentJPA> entity = incidentRepository.findById(id);
        entity.orElseThrow(() -> new RuntimeException(id + " does not exist"));
        if (entity.get().getArchivedDate() != null)
            throw new RuntimeException(id + " does not exist");

        if (!entity.get().getState().equals(REGISTERED))
            throw new RuntimeException(id + " cannot be modified");

        incidentRepository.archiveIncident(id);
    }
}
