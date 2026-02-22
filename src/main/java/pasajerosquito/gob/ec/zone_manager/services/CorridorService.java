package pasajerosquito.gob.ec.zone_manager.services;

import pasajerosquito.gob.ec.zone_manager.dtos.CorridorDTO;

import java.util.List;

public interface CorridorService {

    List<CorridorDTO> getAllCorridors();

    CorridorDTO getCorridorById(int id);

    CorridorDTO createCorridor(CorridorDTO corridorDTO);

    CorridorDTO updateCorridor(int id, CorridorDTO corridorDTO);

    void deleteCorridor(int id);
}
