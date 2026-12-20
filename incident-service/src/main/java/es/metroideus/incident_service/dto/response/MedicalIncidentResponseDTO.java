package es.metroideus.incident_service.dto.response;

import es.metroideus.incident_service.dto.request.IncidentRequestDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MedicalIncidentResponseDTO extends IncidentRequestDTO {

    private Integer numberOfPatients;
    private String medicalEmergencyType;
    private Boolean patientIsConscious;
}
