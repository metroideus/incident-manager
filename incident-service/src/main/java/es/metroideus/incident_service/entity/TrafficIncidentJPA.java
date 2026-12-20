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
@Table(name = "traffic_incident")
@DiscriminatorValue(IncidentCode.TRAFFIC)
public class TrafficIncidentJPA extends IncidentJPA {

    private Integer numberOfVehicles;

    private Integer numberOfInjured;

    private Boolean hasTrappedPeople;

    private Boolean hasFuelLeak;

    private Boolean requiresTrafficControl;
}
