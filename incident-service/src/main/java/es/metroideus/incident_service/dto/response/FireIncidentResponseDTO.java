package es.metroideus.incident_service.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FireIncidentResponseDTO extends IncidentResponseDTO {

    private String fireType;

    private Boolean hasTrappedPeople;

    private Boolean isSpreading;

    private String buildingType;
}
