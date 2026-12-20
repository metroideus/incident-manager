package es.metroideus.incident_service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.Instant;


@Getter
@Setter
@RequiredArgsConstructor
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "code", length = 15)
@Table(name = "Incident")
public class IncidentJPA {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 20, nullable = false, updatable = false)
    private String idNotifier;
    @Column(length = 1000, nullable = false)
    private String description;
    @Column(length = 50)
    private String location;
    @Column(nullable = false)
    private int priority;
    @Column(nullable = false, updatable = false)
    private Instant creationDate;
    @Column(length = 15, nullable = false)
    private String state;
    private Instant archivedDate;

    @PrePersist
    protected void onPersist() {
        this.creationDate = Instant.now();
        this.state = "REGISTERED";
    }
}
