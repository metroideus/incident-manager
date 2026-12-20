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

        //We do a first checking of availability, in order to be efficient
        List<AvailabilityResourceDTO> availabilityResources = checkAvailability(reserveResourceRequestDTO.getRequirements());
        List<AvailabilityResourceDTO> unavailableResources = availabilityResources.stream().filter(availabilityResource ->
                availabilityResource.getMissing() > 0).toList();

        //If there isn't availability, we cancel the reservation and response with info
        if(!unavailableResources.isEmpty()) {
            return ReserveResponseDTO.builder()
                    .incidentId(reserveResourceRequestDTO.getIncidentId())
                    .success(false)
                    .unavailableResources(unavailableResources)
                    .build();
        }

        //We do a transaction to reserve resources with pessimistic blocking
        Map<ResourceType, List<ResourceJPA>> availabilityResourcesJPAMap = getResourcesAvailable(reserveResourceRequestDTO.getRequirements());

        //If there is some resource no available, we cancel the reservation
        if (availabilityResourcesJPAMap.size() < reserveResourceRequestDTO.getRequirements().size()) {
            unavailableResources = reserveResourceRequestDTO.getRequirements().stream()
                    .filter(requirement ->
                            availabilityResourcesJPAMap.getOrDefault(requirement.getType(), Collections.emptyList()).size()
                                    < requirement.getQuantity())
                    .map(requirement -> {
                        int available = availabilityResourcesJPAMap.getOrDefault(requirement.getType(), Collections.emptyList()).size();
                        return AvailabilityResourceDTO.builder()
                                .available(available)
                                .requested(requirement.getQuantity())
                                .build();
                    }).toList();

            return ReserveResponseDTO.builder()
                    .incidentId(reserveResourceRequestDTO.getIncidentId())
                    .success(false)
                    .unavailableResources(unavailableResources)
                    .build();
            }

        //All resources are available. We get the nearest resource by type
        List<ResourceJPA> selectedResources = new ArrayList<>();
        availabilityResourcesJPAMap.forEach((key, value) ->
        {
            Optional<ResourceJPA> resourceJPAMin = value.stream().min(Comparator.comparing(resourceJPA ->
                    GeoUtil.calculateDistance(
                            reserveResourceRequestDTO.getLocation(),
                            new LocationDTO(resourceJPA.getLatitude(), resourceJPA.getLongitude()))));
            resourceJPAMin.ifPresent(selectedResources::add);
        });

        // We make the reservation for each resource and make the response
        List<ResourceDTO> reservedResources = new ArrayList<>();
        selectedResources.forEach(resourceJPA -> {
            resourceJPA.setState(ResourceState.RESERVED);
            resourceRepository.save(resourceJPA);

            reservedResources.add(resourceMapper.resourceToDTO(resourceJPA));
        });
        return ReserveResponseDTO.builder().success(true)
                .incidentId(reserveResourceRequestDTO.getIncidentId())
                .reservedResources(reservedResources)
                .build();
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


