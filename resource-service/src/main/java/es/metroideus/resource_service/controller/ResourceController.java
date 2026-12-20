package es.metroideus.resource_service.controller;

import es.metroideus.resource_service.dto.request.ReserveResourceRequestDTO;
import es.metroideus.resource_service.dto.response.ReserveResponseDTO;
import es.metroideus.resource_service.service.impl.ResourceService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController("/reservations")
@AllArgsConstructor
public class ResourceController {

    private ResourceService resourceService;

    @PostMapping
    public ReserveResponseDTO reserveResource(@Valid @RequestBody ReserveResourceRequestDTO reserveResourceRequestDTO) {
        return resourceService.reserveResource(reserveResourceRequestDTO);
    }
}
