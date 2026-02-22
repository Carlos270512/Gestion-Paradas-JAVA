package pasajerosquito.gob.ec.zone_manager.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pasajerosquito.gob.ec.zone_manager.dtos.CorridorDTO;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.Corridor;
import pasajerosquito.gob.ec.zone_manager.mappers.CorridorMapper;
import pasajerosquito.gob.ec.zone_manager.repositories.CorridorRepository;
import pasajerosquito.gob.ec.zone_manager.services.CorridorService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CorridorServiceImpl implements CorridorService {

    private final CorridorRepository corridorRepository;

    @Override
    public List<CorridorDTO> getAllCorridors() {
        return corridorRepository.findAllActive()
                .stream()
                .map(CorridorMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CorridorDTO getCorridorById(int id) {
        Optional<Corridor> corridor = corridorRepository.findValidById(id);
        return corridor.map(CorridorMapper::toDTO).orElse(null);
    }

    @Override
    public CorridorDTO createCorridor(CorridorDTO corridorDTO) {
        Corridor corridor = CorridorMapper.toEntity(corridorDTO);
        corridor.setStatus("A");
        Corridor savedCorridor = corridorRepository.save(corridor);
        return CorridorMapper.toDTO(savedCorridor);
    }

    @Override
    public CorridorDTO updateCorridor(int id, CorridorDTO corridorDTO) {
        Corridor corridor = corridorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Corridor not found"));

        corridor.setName(corridorDTO.getName());
        corridor.setStatus(corridorDTO.getStatus());

        Corridor updatedCorridor = corridorRepository.save(corridor);
        return CorridorMapper.toDTO(updatedCorridor);
    }

    @Override
    public void deleteCorridor(int id) {
        Optional<Corridor> optionalCorridor = corridorRepository.findById(id);
        if (optionalCorridor.isPresent()) {
            Corridor corridor = optionalCorridor.get();
            corridor.setStatus("E");
            corridorRepository.save(corridor);
        } else {
            throw new RuntimeException("Corridor not found");
        }
    }
}