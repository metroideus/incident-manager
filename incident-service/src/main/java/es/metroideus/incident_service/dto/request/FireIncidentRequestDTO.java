package es.metroideus.incident_service.dto.request;

import es.metroideus.incident_service.dto.request.validation.IOnCreateIncidentValidationGroup;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FireIncidentRequestDTO extends IncidentRequestDTO {

    @NotBlank(message = "Fire type is required", groups = IOnCreateIncidentValidationGroup.class)
    @Size(max = 50)
    private String fireType;

    @NotNull(message = "Has trapped people must be specified", groups = IOnCreateIncidentValidationGroup.class)
    private Boolean hasTrappedPeople;

    @NotNull(message = "Fire spreading status must be specified", groups = IOnCreateIncidentValidationGroup.class)
    private Boolean isSpreading;

    @Size(max = 50)
    private String buildingType;
}
