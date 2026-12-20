package es.metroideus.incident_service.dto.response;

import es.metroideus.incident_service.dto.request.IncidentRequestDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TrafficIncidentResponseDTO extends IncidentRequestDTO {
    private Integer numberOfVehicles;
    private Integer numberOfInjured;

    private Boolean hasTrappedPeople;

    private Boolean hasFuelLeak;

    private Boolean requiresTrafficControl;
}
