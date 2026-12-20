package es.metroideus.incident_service.controller;

import es.metroideus.incident_service.dto.request.IncidentRequestDTO;
import es.metroideus.incident_service.dto.request.validation.IOnCreateIncidentValidationGroup;
import es.metroideus.incident_service.dto.request.validation.IOnUpdateIncidentValidationGroup;
import es.metroideus.incident_service.dto.response.IncidentResponseDTO;
import es.metroideus.incident_service.service.IIncidentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/incidents")
public class IncidentController {

    private final IIncidentService iIncidentService;

    @GetMapping
    public List<IncidentResponseDTO> getIncidents(final Pageable pageable) {
        return iIncidentService.findAll(pageable);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void saveIncident(@Validated(IOnCreateIncidentValidationGroup.class)
                             @RequestBody final IncidentRequestDTO incidentDTO) {
        iIncidentService.createIncident(incidentDTO);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateIncident(@PathVariable final Long id,
                               @Validated(IOnUpdateIncidentValidationGroup.class)
                               @RequestBody final IncidentRequestDTO incidentDTO) {
        iIncidentService.updateIncident(id, incidentDTO);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteIncident(final Long id) {
        iIncidentService.deleteIncident(id);
    }

}
