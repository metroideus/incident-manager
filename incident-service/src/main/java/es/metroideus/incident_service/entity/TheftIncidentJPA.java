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
@Table(name = "theft_incident")
@DiscriminatorValue(IncidentCode.THEFT)
public class TheftIncidentJPA extends IncidentJPA {

    private String theftType;

    private Integer numberOfSuspects;

    private Boolean suspectsPresent;

    private Boolean violenceInvolved;
}
