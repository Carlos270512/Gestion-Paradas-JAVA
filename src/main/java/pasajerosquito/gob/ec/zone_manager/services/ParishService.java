package pasajerosquito.gob.ec.zone_manager.services;

import pasajerosquito.gob.ec.zone_manager.dtos.ParishDTO;

import java.util.List;

public interface ParishService {
    List<ParishDTO> getAllParishes();
    ParishDTO getParishById(int id);
    ParishDTO createParish(ParishDTO parishDTO);
    ParishDTO updateParish(int id, ParishDTO parishDTO);
    void deleteParish(int id);
}