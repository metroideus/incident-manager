package es.metroideus.incident_service.repository;

import es.metroideus.incident_service.entity.IncidentJPA;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface IIncidentRepository extends JpaRepository<IncidentJPA, Long> {

    @Modifying
    @Query("UPDATE IncidentJPA inc SET inc.archivedDate = CURRENT_TIMESTAMP WHERE inc.id = :id AND inc.archivedDate IS NULL")
    void archiveIncident(final Long id);
}

