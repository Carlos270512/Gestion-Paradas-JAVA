package pasajerosquito.gob.ec.zone_manager.services;

import pasajerosquito.gob.ec.zone_manager.dtos.NeighborhoodDTO;

import java.util.List;

public interface NeighborhoodService {
    List<NeighborhoodDTO> getAllActiveCached();
    List<NeighborhoodDTO> getAllCached();
    NeighborhoodDTO getById(Integer id);
    NeighborhoodDTO createNeighborhood(NeighborhoodDTO neighborhoodDTO);
    NeighborhoodDTO updateNeighborhood(Integer id, NeighborhoodDTO neighborhoodDTO);
    void deleteNeighborhood(Integer id);
}
