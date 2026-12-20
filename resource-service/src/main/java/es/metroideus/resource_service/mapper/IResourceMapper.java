package es.metroideus.resource_service.mapper;

import es.metroideus.resource_service.dto.response.ResourceDTO;
import es.metroideus.resource_service.entity.ResourceJPA;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IResourceMapper {

    ResourceDTO resourceToDTO(ResourceJPA resource);
}
