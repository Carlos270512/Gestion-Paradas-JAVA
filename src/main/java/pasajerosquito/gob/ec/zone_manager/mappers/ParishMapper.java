package pasajerosquito.gob.ec.zone_manager.mappers;

import pasajerosquito.gob.ec.zone_manager.dtos.ParishDTO;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.Parish;

public class ParishMapper {

    public static ParishDTO toDTO(Parish parish) {
        if (parish == null) {
            return null;
        }

        ParishDTO parishDTO = new ParishDTO();
        parishDTO.setId(parish.getId());
        parishDTO.setAdminCode(parish.getAdminCode());
        parishDTO.setName(parish.getName());
        parishDTO.setStatus(parish.getStatus());

        return parishDTO;
    }

    public static Parish toEntity(ParishDTO parishDTO) {
        if (parishDTO == null) {
            return null;
        }

        Parish parish = new Parish();
        parish.setId(parishDTO.getId());
        parish.setAdminCode(parishDTO.getAdminCode());
        parish.setName(parishDTO.getName());
        parish.setStatus(parishDTO.getStatus());

        return parish;
    }
}