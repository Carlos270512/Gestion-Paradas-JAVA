package pasajerosquito.gob.ec.zone_manager.mappers;

import pasajerosquito.gob.ec.zone_manager.dtos.NeighborhoodDTO;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.Neighborhood;

public class NeighborhoodMapper {
    public static NeighborhoodDTO toDTO(Neighborhood neighborhood) {
        if (neighborhood == null) {
            return null;
        }

        return new NeighborhoodDTO(
                neighborhood.getId(),
                neighborhood.getStopCode(),
                neighborhood.getName(),
                neighborhood.getStatus()
        );
    }

    public static Neighborhood toEntity(NeighborhoodDTO neighborhoodDTO) {
        if (neighborhoodDTO == null) {
            return null;
        }

        Neighborhood neighborhood = new Neighborhood();
        if (neighborhoodDTO.id() != null) {
            neighborhood.setId(neighborhoodDTO.id());
        }
        neighborhood.setStopCode(neighborhoodDTO.stopCode());
        neighborhood.setName(neighborhoodDTO.name());
        neighborhood.setStatus(neighborhoodDTO.status());
        return neighborhood;
    }
}
