package pasajerosquito.gob.ec.zone_manager.services;

import pasajerosquito.gob.ec.zone_manager.dtos.StopDTO;

import java.util.List;

public interface StopService {
    List<StopDTO> getAllStops();
    StopDTO getStopById(int id);
    StopDTO createStop(StopDTO stopDTO);
    StopDTO updateStop(int id, StopDTO stopDTO);
    void deleteStop(int id);
}
