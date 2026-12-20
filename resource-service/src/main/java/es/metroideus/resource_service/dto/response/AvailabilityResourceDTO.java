package es.metroideus.resource_service.dto.response;

import es.metroideus.resource_service.data.ResourceType;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class AvailabilityResourceDTO {

    private ResourceType type;

    private int requested;

    private int available;

    public int getMissing(){
        if(available > requested){
            return 0;
        }
        return requested - available;
    }
}
