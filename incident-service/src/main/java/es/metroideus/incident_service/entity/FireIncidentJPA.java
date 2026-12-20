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
@Table(name = "fire_incident")
@DiscriminatorValue(IncidentCode.FIRE)
public class FireIncidentJPA extends IncidentJPA {

    private String fireType;

    private Boolean hasTrappedPeople;

    private Boolean isSpreading;

    private String buildingType;
}
