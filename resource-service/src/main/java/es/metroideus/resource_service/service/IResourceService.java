package es.metroideus.resource_service.service;

import es.metroideus.resource_service.dto.request.ReserveResourceRequestDTO;
import es.metroideus.resource_service.dto.response.ReserveResponseDTO;

public interface IResourceService {

    public ReserveResponseDTO reserveResource(ReserveResourceRequestDTO reserveResourceRequestDTO);
}
