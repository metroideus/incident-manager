package es.metroideus.resource_service.service.impl;

import es.metroideus.resource_service.data.ResourceState;
import es.metroideus.resource_service.data.ResourceType;
import es.metroideus.resource_service.dto.LocationDTO;
import es.metroideus.resource_service.dto.ResourceQuantityDTO;
import es.metroideus.resource_service.dto.request.ReserveResourceRequestDTO;
import es.metroideus.resource_service.dto.response.AvailabilityResourceDTO;
import es.metroideus.resource_service.dto.response.ReserveResponseDTO;
import es.metroideus.resource_service.dto.response.ResourceDTO;
import es.metroideus.resource_service.entity.ResourceJPA;
import es.metroideus.resource_service.mapper.IResourceMapper;
import es.metroideus.resource_service.repository.IResourceRepository;
import es.metroideus.resource_service.service.IResourceService;
import es.metroideus.resource_service.util.geo.GeoUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ResourceService implements IResourceService {

    private final IResourceRepository resourceRepository;
    private final IResourceMapper resourceMapper;

    @Transactional
    @Override
    public ReserveResponseDTO reserveResource(ReserveResourceRequestDTO reserveResourceRequestDTO) {

        //We do a transaction to reserve resources with pessimistic blocking
        Map<ResourceType, List<ResourceJPA>> resourcesJPAMap = getResourcesAvailable(reserveResourceRequestDTO.getRequirements());

        //We get the nearest resources by type
        List<ResourceDTO> reservedResources = new ArrayList<>();
        reserveResourceRequestDTO.getRequirements().forEach(requirement -> {
            List<ResourceJPA> resourceList = resourcesJPAMap.getOrDefault(requirement.getType(), Collections.emptyList());
            reservedResources.addAll(reserveResourcesByProximity(resourceList,requirement.getQuantity(), reserveResourceRequestDTO.getLocation() ));
        });

        List<AvailabilityResourceDTO> unavailableResources = checkUnavailableResourcesFromJPAMap(
                reserveResourceRequestDTO.getRequirements(), resourcesJPAMap);

        return ReserveResponseDTO.builder().success(unavailableResources.isEmpty())
                .incidentId(reserveResourceRequestDTO.getIncidentId())
                .reservedResources(reservedResources)
                .unavailableResources(unavailableResources)
                .build();
    }

    private List<ResourceDTO> reserveResourcesByProximity(List<ResourceJPA> resourceList, int quantity, LocationDTO targetLocation) {

        List<ResourceDTO> resourceDTOList = new ArrayList<>();
        resourceList.sort(Comparator.comparing(resourceJPA ->
                GeoUtil.calculateDistance(targetLocation, new LocationDTO(resourceJPA.getLatitude(), resourceJPA.getLongitude()))));

        resourceList.stream().limit(quantity).forEach(resourceJPA -> {
            resourceJPA.setState(ResourceState.RESERVED);
            resourceRepository.save(resourceJPA);
            resourceDTOList.add(resourceMapper.resourceToDTO(resourceJPA));
        });
        return resourceDTOList;
    }

    public Map<ResourceType, List<ResourceJPA>> getResourcesAvailable(List<ResourceQuantityDTO> requirements) {
        List<ResourceJPA> resources =
                resourceRepository.findAvailableResourcesForUpdate(
                        requirements.stream().map(ResourceQuantityDTO::getType).toList()
                );
        Map<ResourceType, List<ResourceJPA>> resourcesAvailable = new HashMap<>();
        resources.forEach(resource -> {
            resourcesAvailable.computeIfAbsent(resource.getType(), k -> new ArrayList<ResourceJPA>())
                    .add(resource);
        });
        return resourcesAvailable;
    }

    private List<AvailabilityResourceDTO> checkUnavailableResourcesFromJPAMap(List<ResourceQuantityDTO> requirements, Map<ResourceType, List<ResourceJPA>> resourcesJPAMap) {
        return requirements.stream()
                .filter(requirement ->
                        resourcesJPAMap.getOrDefault(requirement.getType(), Collections.emptyList()).size()
                                < requirement.getQuantity())
                .map(requirement -> {
                    int available = resourcesJPAMap.getOrDefault(requirement.getType(), Collections.emptyList()).size();
                    return AvailabilityResourceDTO.builder()
                            .available(available)
                            .requested(requirement.getQuantity())
                            .type(requirement.getType())
                            .build();
                }).toList();
    }

    public List<AvailabilityResourceDTO> checkAvailability(List<ResourceQuantityDTO> requirements) {

        List<ResourceQuantityDTO> availabilityResources = resourceRepository
                .checkAvailability(requirements.stream()
                        .map(ResourceQuantityDTO::getType).toList());

        Map<ResourceType, Integer> availabilityResourceMap = availabilityResources.stream()
                .collect(Collectors.toMap(ResourceQuantityDTO::getType,
                        ResourceQuantityDTO::getQuantity));

        return requirements.stream().map(requirement ->
        {
            int available = availabilityResourceMap
                    .getOrDefault(requirement.getType(), 0);
            return AvailabilityResourceDTO.builder()
                    .type(requirement.getType())
                    .available(available)
                    .requested(requirement.getQuantity()).build();

        }).toList();


    }
}


