package pasajerosquito.gob.ec.zone_manager.services;

import pasajerosquito.gob.ec.zone_manager.dtos.ZonalAdministrationDTO;

import java.util.List;

public interface ZonalAdministrationService {
    List<ZonalAdministrationDTO> getAllZonalAdministrations();
    ZonalAdministrationDTO getZonalAdministrationById(int id);
    ZonalAdministrationDTO createZonalAdministration(ZonalAdministrationDTO zonalAdministrationDTO);
    ZonalAdministrationDTO updateZonalAdministration(int id, ZonalAdministrationDTO zonalAdministrationDTO);
    void deleteZonalAdministration(int id);
}