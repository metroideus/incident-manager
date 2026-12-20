package es.metroideus.incident_service.entity;

import es.metroideus.incident_service.data.IncidentCode;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
@Entity
@Table(name = "medical_incident")
@DiscriminatorValue(IncidentCode.MEDICAL)
public class MedicalIncidentJPA extends IncidentJPA {

    private Integer numberOfPatients;

    private String medicalEmergencyType;

    private Boolean patientIsConscious;
}
