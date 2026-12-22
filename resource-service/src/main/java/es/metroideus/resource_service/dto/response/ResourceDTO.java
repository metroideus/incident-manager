package es.metroideus.resource_service.dto.response;

import es.metroideus.resource_service.data.ResourceState;
import es.metroideus.resource_service.data.ResourceType;
import es.metroideus.resource_service.dto.LocationDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResourceDTO {

    private Long id;
    private String name;
    private ResourceType type;
    private ResourceState state;
    private String description;
    LocationDTO location;
}
