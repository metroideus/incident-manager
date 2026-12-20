package es.metroideus.resource_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LocationDTO {

    public LocationDTO(Double  latitude, Double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }
    private Double latitude;
    private Double longitude;
}
