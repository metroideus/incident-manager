package es.metroideus.incident_service.dto.response;

import es.metroideus.incident_service.dto.request.IncidentRequestDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TheftIncidentResponseDTO extends IncidentRequestDTO {
    private String theftType;
    private Integer numberOfSuspects;

    private Boolean suspectsPresent;

    private Boolean violenceInvolved;
}
