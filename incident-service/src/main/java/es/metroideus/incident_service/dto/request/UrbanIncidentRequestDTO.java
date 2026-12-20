package es.metroideus.incident_service.dto.request;

import es.metroideus.incident_service.dto.request.validation.IOnCreateIncidentValidationGroup;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UrbanIncidentRequestDTO extends IncidentRequestDTO {

    @NotBlank(message = "Urban issue type is required", groups = IOnCreateIncidentValidationGroup.class)
    @Size(max = 100)
    private String urbanIssueType;

    @NotNull(groups = IOnCreateIncidentValidationGroup.class)
    private Boolean affectsTraffic;

    @NotNull(groups = IOnCreateIncidentValidationGroup.class)
    private Boolean affectsPedestrians;

    @NotNull(groups = IOnCreateIncidentValidationGroup.class)
    private Boolean requiresRoadClosure;
}
