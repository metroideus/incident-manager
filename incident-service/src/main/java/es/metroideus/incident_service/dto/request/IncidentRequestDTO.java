package es.metroideus.incident_service.dto.request;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import es.metroideus.incident_service.data.IncidentCode;
import es.metroideus.incident_service.dto.request.validation.IOnCreateIncidentValidationGroup;
import es.metroideus.incident_service.dto.request.validation.IOnUpdateIncidentValidationGroup;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "code",
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = TrafficIncidentRequestDTO.class, name = IncidentCode.TRAFFIC),
        @JsonSubTypes.Type(value = FireIncidentRequestDTO.class, name = IncidentCode.FIRE),
        @JsonSubTypes.Type(value = MedicalIncidentRequestDTO.class, name = IncidentCode.MEDICAL),
        @JsonSubTypes.Type(value = TheftIncidentRequestDTO.class, name = IncidentCode.THEFT),
        @JsonSubTypes.Type(value = UrbanIncidentRequestDTO.class, name = IncidentCode.URBAN),
        @JsonSubTypes.Type(value = IncidentRequestDTO.class, name = IncidentCode.OTHER)
})
public class IncidentRequestDTO {

    @Null(groups = IOnUpdateIncidentValidationGroup.class)
    @NotNull(groups = IOnCreateIncidentValidationGroup.class)
    @Size(min = 1, max = 20)
    private String idNotifier;

    @NotNull(groups = IOnCreateIncidentValidationGroup.class)
    @Size(min = 10, max = 1000)
    private String description;

    @NotNull(groups = IOnCreateIncidentValidationGroup.class)
    private String code;

    @Size(max = 50)
    private String location;

    @NotNull(groups = IOnCreateIncidentValidationGroup.class)
    @PositiveOrZero
    private int priority;

}
