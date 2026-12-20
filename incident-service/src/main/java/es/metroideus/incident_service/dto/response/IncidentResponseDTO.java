package es.metroideus.incident_service.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class IncidentResponseDTO {
    private Long id;
    private String idNotifier;
    private String description;
    private String code;
    private String location;
    private int priority;
    private String state;
    private Instant creationDate;

}
