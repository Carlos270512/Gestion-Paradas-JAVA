package pasajerosquito.gob.ec.zone_manager.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pasajerosquito.gob.ec.zone_manager.dtos.NeighborhoodDTO;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.Neighborhood;
import pasajerosquito.gob.ec.zone_manager.mappers.NeighborhoodMapper;
import pasajerosquito.gob.ec.zone_manager.repositories.NeighborhoodRepository;
import pasajerosquito.gob.ec.zone_manager.services.NeighborhoodService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class NeighborhoodServiceImpl implements NeighborhoodService {

    @Autowired
    private NeighborhoodRepository neighborhoodRepository;

    @Override
    public List<NeighborhoodDTO> getAllActiveCached() {
        return neighborhoodRepository.findAllActive().stream()
                .map(NeighborhoodMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<NeighborhoodDTO> getAllCached() {
        return neighborhoodRepository.findAll().stream()
                .map(NeighborhoodMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public NeighborhoodDTO getById(Integer id) {
        return neighborhoodRepository.findValidById(id)
                .map(NeighborhoodMapper::toDTO)
                .orElse(null);
    }

    @Override
    public NeighborhoodDTO createNeighborhood(NeighborhoodDTO neighborhoodDTO) {
        Neighborhood neighborhood = NeighborhoodMapper.toEntity(neighborhoodDTO);
        neighborhood = neighborhoodRepository.save(neighborhood);
        return NeighborhoodMapper.toDTO(neighborhood);
    }

    @Override
    public NeighborhoodDTO updateNeighborhood(Integer id, NeighborhoodDTO neighborhoodDTO) {
        if (!neighborhoodRepository.existsById(id)) {
            return null;
        }
        Neighborhood neighborhood = NeighborhoodMapper.toEntity(neighborhoodDTO);
        neighborhood.setId(id);
        neighborhood = neighborhoodRepository.save(neighborhood);
        return NeighborhoodMapper.toDTO(neighborhood);
    }

    @Override
    public void deleteNeighborhood(Integer id) {
        Neighborhood neighborhood = neighborhoodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Neighborhood not found"));
        neighborhood.setStatus("E");
        neighborhoodRepository.save(neighborhood);
    }
}