package es.metroideus.incident_service.dto.request;

import es.metroideus.incident_service.dto.request.validation.IOnCreateIncidentValidationGroup;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TheftIncidentRequestDTO extends IncidentRequestDTO {

    @NotBlank(message = "Theft type is required", groups = IOnCreateIncidentValidationGroup.class)
    @Size(max = 100)
    private String theftType;

    @Min(0)
    @Max(100)
    private Integer numberOfSuspects;

    @NotNull(message = "Suspects presence must be specified", groups = IOnCreateIncidentValidationGroup.class)
    private Boolean suspectsPresent;

    @NotNull(message = "Violence involvement must be specified", groups = IOnCreateIncidentValidationGroup.class)
    private Boolean violenceInvolved;
}
