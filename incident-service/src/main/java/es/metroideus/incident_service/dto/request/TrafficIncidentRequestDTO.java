package es.metroideus.incident_service.dto.request;

import es.metroideus.incident_service.dto.request.validation.IOnCreateIncidentValidationGroup;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TrafficIncidentRequestDTO extends IncidentRequestDTO {
    @NotNull(message = "Number of vehicles is required", groups = IOnCreateIncidentValidationGroup.class)
    @Min(value = 1, message = "There must be at least one vehicle")
    @Max(value = 100)
    private Integer numberOfVehicles;

    @NotNull(message = "Number of injured people is required", groups = IOnCreateIncidentValidationGroup.class)
    @Min(0)
    @Max(1000)
    private Integer numberOfInjured;

    @NotNull(message = "Has trapped people must be specified", groups = IOnCreateIncidentValidationGroup.class)
    private Boolean hasTrappedPeople;

    @NotNull(message = "Fuel leak status must be specified", groups = IOnCreateIncidentValidationGroup.class)
    private Boolean hasFuelLeak;

    @NotNull(message = "Traffic control requirement must be specified", groups = IOnCreateIncidentValidationGroup.class)
    private Boolean requiresTrafficControl;
}
