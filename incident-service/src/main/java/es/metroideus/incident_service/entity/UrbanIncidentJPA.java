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
@Table(name = "urban_incident")
@DiscriminatorValue(IncidentCode.URBAN)
public class UrbanIncidentJPA extends IncidentJPA {

    private String urbanIssueType;

    private Boolean affectsTraffic;

    private Boolean affectsPedestrians;

    private Boolean requiresRoadClosure;

    private String affectedAreaDescription;
}
