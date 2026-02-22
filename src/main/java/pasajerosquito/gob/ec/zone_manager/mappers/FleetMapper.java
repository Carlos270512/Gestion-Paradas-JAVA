package pasajerosquito.gob.ec.zone_manager.mappers;

import pasajerosquito.gob.ec.zone_manager.dtos.FleetDTO;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.Fleet;

public class FleetMapper {

    public static FleetDTO toDTO(Fleet fleet) {
        if (fleet == null) {
            return null;
        }

        FleetDTO fleetDTO = new FleetDTO();
        fleetDTO.setId(fleet.getId());
        fleetDTO.setCorridorCode(fleet.getCorridorCode());
        fleetDTO.setName(fleet.getName());
        fleetDTO.setStatus(fleet.getStatus());

        return fleetDTO;
    }

    public static Fleet toEntity(FleetDTO fleetDTO) {
        if (fleetDTO == null) {
            return null;
        }

        Fleet fleet = new Fleet();
        fleet.setId(fleetDTO.getId());
        fleet.setCorridorCode(fleetDTO.getCorridorCode());
        fleet.setName(fleetDTO.getName());
        fleet.setStatus(fleetDTO.getStatus());

        return fleet;
    }
}
