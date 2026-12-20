package es.metroideus.incident_service.mapper;

import es.metroideus.incident_service.dto.request.*;
import es.metroideus.incident_service.dto.response.IncidentResponseDTO;
import es.metroideus.incident_service.entity.*;
import jakarta.persistence.DiscriminatorValue;
import org.mapstruct.*;

import java.time.Instant;

@Mapper(componentModel = "spring", imports = Instant.class,
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface IncidentMapper {

    @SubclassMapping(
            source = TrafficIncidentRequestDTO.class,
            target = TrafficIncidentJPA.class
    )
    @SubclassMapping(
            source = FireIncidentRequestDTO.class,
            target = FireIncidentJPA.class
    )
    @SubclassMapping(
            source = MedicalIncidentRequestDTO.class,
            target = MedicalIncidentJPA.class
    )
    @SubclassMapping(
            source = TheftIncidentRequestDTO.class,
            target = TheftIncidentJPA.class
    )
    @SubclassMapping(
            source = UrbanIncidentRequestDTO.class,
            target = UrbanIncidentJPA.class
    )
    IncidentJPA toJPA(IncidentRequestDTO incidentResponseDTO);

    void updateJPA(IncidentRequestDTO dto, @MappingTarget IncidentJPA entity);

    void updateJPA(UrbanIncidentRequestDTO dto, @MappingTarget UrbanIncidentJPA entity);

    void updateJPA(TheftIncidentRequestDTO dto, @MappingTarget TheftIncidentJPA entity);

    void updateJPA(MedicalIncidentRequestDTO dto, @MappingTarget MedicalIncidentJPA entity);

    void updateJPA(FireIncidentRequestDTO dto, @MappingTarget FireIncidentJPA entity);

    void updateJPA(TrafficIncidentRequestDTO dto, @MappingTarget TrafficIncidentJPA entity);


    default void updateIncident(
            final IncidentRequestDTO request,
            final IncidentJPA incident) {

        if (request instanceof final TrafficIncidentRequestDTO trafficRequest
                && incident instanceof final TrafficIncidentJPA traffic) {

            updateJPA(trafficRequest, traffic);

        } else if (request instanceof final FireIncidentRequestDTO fireRequest
                && incident instanceof final FireIncidentJPA fire) {

            updateJPA(fireRequest, fire);

        } else if (request instanceof final MedicalIncidentRequestDTO medicalRequest
                && incident instanceof final MedicalIncidentJPA medical) {

            updateJPA(medicalRequest, medical);

        } else if (request instanceof final TheftIncidentRequestDTO theftRequest
                && incident instanceof final TheftIncidentJPA theft) {

            updateJPA(theftRequest, theft);

        } else if (request instanceof final UrbanIncidentRequestDTO urbanRequest
                && incident instanceof final UrbanIncidentJPA urban) {

            updateJPA(urbanRequest, urban);

        } else if (request.getClass() == IncidentRequestDTO.class
                && incident.getClass() == IncidentJPA.class) {

            updateJPA(request, incident);

        } else {
            throw new IllegalArgumentException(
                    "The request type does not match the incident type"
            );
        }
    }

    @Mapping(target = "code", expression = "java(getIncidentCode(incidentJPA))")
    IncidentResponseDTO toDTO(IncidentJPA incidentJPA);

    default String getIncidentCode(final IncidentJPA incident) {
        final DiscriminatorValue annotation =
                incident.getClass().getAnnotation(DiscriminatorValue.class);

        if (annotation != null) {
            return annotation.value();
        }
        return "OTHER";
    }
}
