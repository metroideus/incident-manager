package es.metroideus.resource_service.mapper;

import es.metroideus.resource_service.dto.response.ResourceDTO;
import es.metroideus.resource_service.entity.ResourceJPA;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IResourceMapper {

    @Mapping(target = "location",
            expression = "java(new es.metroideus.resource_service.dto.LocationDTO(resource.getLatitude(),resource.getLongitude()))")
    ResourceDTO resourceToDTO(ResourceJPA resource);
}
