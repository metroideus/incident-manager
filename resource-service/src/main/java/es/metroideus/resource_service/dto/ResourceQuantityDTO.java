package es.metroideus.resource_service.dto;

import es.metroideus.resource_service.data.ResourceType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResourceQuantityDTO {

    public ResourceQuantityDTO(ResourceType type, Long quantity) {
        this.type = type;
        this.quantity = quantity.intValue();
    }

    @NotNull
    private ResourceType type;

    @NotNull
    @Min(1)
    private Integer quantity;
}
