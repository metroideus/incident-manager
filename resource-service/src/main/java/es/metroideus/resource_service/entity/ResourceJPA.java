package es.metroideus.resource_service.entity;

import es.metroideus.resource_service.data.ResourceState;
import es.metroideus.resource_service.data.ResourceType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "resource")
public class ResourceJPA {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50, nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private ResourceType type;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private ResourceState state;

    @Column(length = 100, nullable = false)
    private String description;

    @Column
    private Double latitude;

    @Column
    private Double longitude;

    @Column(nullable = false, updatable = false)
    private Instant creationDate;

    private Instant archivedDate;

    @PrePersist
    protected void onPersist() {
        this.creationDate = Instant.now();
        this.state = ResourceState.AVAILABLE;
    }
}
