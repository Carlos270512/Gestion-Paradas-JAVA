package pasajerosquito.gob.ec.zone_manager.mappers;

import pasajerosquito.gob.ec.zone_manager.dtos.ZonalAdministrationDTO;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.ZonalAdministration;

public class ZonalAdministrationMapper {

    public static ZonalAdministrationDTO toDTO(ZonalAdministration zonalAdministration) {
        if (zonalAdministration == null) {
            return null;
        }

        ZonalAdministrationDTO zonalAdministrationDTO = new ZonalAdministrationDTO();
        zonalAdministrationDTO.setId(zonalAdministration.getId());
        zonalAdministrationDTO.setName(zonalAdministration.getName());
        zonalAdministrationDTO.setMunicipality(zonalAdministration.getMunicipality());
        zonalAdministrationDTO.setStatus(zonalAdministration.getStatus());

        return zonalAdministrationDTO;
    }

    public static ZonalAdministration toEntity(ZonalAdministrationDTO zonalAdministrationDTO) {
        if (zonalAdministrationDTO == null) {
            return null;
        }

        ZonalAdministration zonalAdministration = new ZonalAdministration();
        zonalAdministration.setId(zonalAdministrationDTO.getId());
        zonalAdministration.setName(zonalAdministrationDTO.getName());
        zonalAdministration.setMunicipality(zonalAdministrationDTO.getMunicipality());
        zonalAdministration.setStatus(zonalAdministrationDTO.getStatus());

        return zonalAdministration;
    }
}