package pasajerosquito.gob.ec.zone_manager.services;

import pasajerosquito.gob.ec.zone_manager.dtos.FleetDTO;

import java.util.List;

public interface FleetService {
    List<FleetDTO> getAllFleets();
    FleetDTO getFleetById(int id);
    FleetDTO createFleet(FleetDTO fleetDTO);
    FleetDTO updateFleet(int id, FleetDTO fleetDTO);
    void deleteFleet(int id);
}
