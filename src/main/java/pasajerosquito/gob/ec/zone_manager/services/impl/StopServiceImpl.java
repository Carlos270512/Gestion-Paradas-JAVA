// src/main/java/pasajerosquito/gob/ec/zone_manager/services/impl/StopServiceImpl.java
package pasajerosquito.gob.ec.zone_manager.services.impl;

import org.springframework.stereotype.Service;
import pasajerosquito.gob.ec.zone_manager.dtos.StopDTO;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.Stop;
import pasajerosquito.gob.ec.zone_manager.mappers.StopMapper;
import pasajerosquito.gob.ec.zone_manager.repositories.StopRepository;
import pasajerosquito.gob.ec.zone_manager.services.StopService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StopServiceImpl implements StopService {

    private final StopRepository stopRepository;

    public StopServiceImpl(StopRepository stopRepository) {
        this.stopRepository = stopRepository;
    }

    @Override
    public List<StopDTO> getAllStops() {
        return stopRepository.findAllActive()
                .stream()
                .map(StopMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public StopDTO getStopById(int id) {
        Optional<Stop> stop = stopRepository.findValidById(id);
        return stop.map(StopMapper::toDTO).orElse(null);
    }

    @Override
    public StopDTO createStop(StopDTO stopDTO) {
        Stop stop = StopMapper.toEntity(stopDTO);
        stop.setStatus("A"); // Estado activo por defecto
        Stop savedStop = stopRepository.save(stop);
        return StopMapper.toDTO(savedStop);
    }

    @Override
    public StopDTO updateStop(int id, StopDTO stopDTO) {
        Optional<Stop> optionalStop = stopRepository.findById(id);
        if (optionalStop.isEmpty() || "E".equals(optionalStop.get().getStatus())) {
            return null;
        }

        Stop stop = optionalStop.get();
        stop.setName(stopDTO.getName());
        stop.setStatus(stopDTO.getStatus());

        Stop updatedStop = stopRepository.save(stop);
        return StopMapper.toDTO(updatedStop);
    }

    @Override
    public void deleteStop(int id) {
        Optional<Stop> optionalStop = stopRepository.findById(id);
        if (optionalStop.isPresent()) {
            Stop stop = optionalStop.get();
            stop.setStatus("E"); // Marcar como eliminado
            stopRepository.save(stop);
        }
    }
}