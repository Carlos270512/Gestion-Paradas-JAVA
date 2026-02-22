package pasajerosquito.gob.ec.zone_manager.mappers;

import pasajerosquito.gob.ec.zone_manager.dtos.CorridorDTO;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.Corridor;

public class CorridorMapper {

    public static CorridorDTO toDTO(Corridor corridor) {
        if (corridor == null) {
            return null;
        }

        CorridorDTO corridorDTO = new CorridorDTO();
        corridorDTO.setId(corridor.getId());
        corridorDTO.setName(corridor.getName());
        corridorDTO.setStatus(corridor.getStatus());

        return corridorDTO;
    }

    public static Corridor toEntity(CorridorDTO corridorDTO) {
        if (corridorDTO == null) {
            return null;
        }

        Corridor corridor = new Corridor();
        corridor.setId(corridorDTO.getId());
        corridor.setName(corridorDTO.getName());
        corridor.setStatus(corridorDTO.getStatus());

        return corridor;
    }
}
