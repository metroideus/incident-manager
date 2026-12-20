package es.metroideus.incident_service.dto.request;

import es.metroideus.incident_service.dto.request.validation.IOnCreateIncidentValidationGroup;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MedicalIncidentRequestDTO extends IncidentRequestDTO {

    @NotNull(message = "Number of patients is required", groups = IOnCreateIncidentValidationGroup.class)
    @Min(1)
    @Max(1000)
    private Integer numberOfPatients;

    @NotBlank(message = "Medical emergency type is required", groups = IOnCreateIncidentValidationGroup.class)
    @Size(max = 100)
    private String medicalEmergencyType;

    @NotNull(message = "Patient consciousness status must be specified", groups = IOnCreateIncidentValidationGroup.class)
    private Boolean patientIsConscious;
}
