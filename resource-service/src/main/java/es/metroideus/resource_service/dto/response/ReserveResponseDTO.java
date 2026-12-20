package es.metroideus.resource_service.dto.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
public class ReserveResponseDTO {

    private boolean success;

    private Long incidentId;

    private List<ResourceDTO> reservedResources;

    private List<AvailabilityResourceDTO> unavailableResources;
}
