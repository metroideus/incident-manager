package es.metroideus.resource_service.repository;

import es.metroideus.resource_service.data.ResourceType;
import es.metroideus.resource_service.dto.ResourceQuantityDTO;
import es.metroideus.resource_service.entity.ResourceJPA;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IResourceRepository extends JpaRepository<ResourceJPA, Long> {


    @Query("""
        Select new es.metroideus.resource_service.dto.ResourceQuantityDTO(r.type, count(*)) 
            from ResourceJPA r
                where r.type in :resourceTypes
                and r.state = es.metroideus.resource_service.data.ResourceState.AVAILABLE
            group by r.type
    """)
    List<ResourceQuantityDTO> checkAvailability(List<ResourceType> resourceTypes);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
    SELECT r FROM ResourceJPA r
    WHERE r.type in :resourceTypes
    AND r.state = 'AVAILABLE'
    ORDER BY r.id
    """)
    List<ResourceJPA> findAvailableResourcesForUpdate(
            List<ResourceType> resourceTypes
    );
}
