package es.metroideus.resource_service.dto.request;

import es.metroideus.resource_service.dto.LocationDTO;
import es.metroideus.resource_service.dto.ResourceQuantityDTO;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ReserveResourceRequestDTO {

    private Long incidentId;

    private LocationDTO location;

    private List<ResourceQuantityDTO> requirements;
}
