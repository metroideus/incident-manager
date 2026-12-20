package es.metroideus.incident_service.dto.response;

import es.metroideus.incident_service.dto.request.IncidentRequestDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UrbanIncidentResponseDTO extends IncidentRequestDTO {
    private String urbanIssueType;

    private Boolean affectsTraffic;

    private Boolean affectsPedestrians;

    private Boolean requiresRoadClosure;
}
