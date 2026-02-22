// src/main/java/pasajerosquito/gob/ec/zone_manager/services/impl/FleetServiceImpl.java
package pasajerosquito.gob.ec.zone_manager.services.impl;

import org.springframework.stereotype.Service;
import pasajerosquito.gob.ec.zone_manager.dtos.FleetDTO;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.Fleet;
import pasajerosquito.gob.ec.zone_manager.mappers.FleetMapper;
import pasajerosquito.gob.ec.zone_manager.repositories.FleetRepository;
import pasajerosquito.gob.ec.zone_manager.services.FleetService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FleetServiceImpl implements FleetService {

    private final FleetRepository fleetRepository;

    public FleetServiceImpl(FleetRepository fleetRepository) {
        this.fleetRepository = fleetRepository;
    }

    @Override
    public List<FleetDTO> getAllFleets() {
        List<Fleet> fleets = fleetRepository.findAllActive();
        return fleets.stream()
                .map(FleetMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public FleetDTO getFleetById(int id) {
        Optional<Fleet> fleet = fleetRepository.findValidById(id);
        return fleet.map(FleetMapper::toDTO).orElse(null);
    }

    @Override
    public FleetDTO createFleet(FleetDTO fleetDTO) {
        Fleet fleet = FleetMapper.toEntity(fleetDTO);
        fleet.setStatus("A"); // Estado activo por defecto
        fleet = fleetRepository.save(fleet);
        return FleetMapper.toDTO(fleet);
    }

    @Override
    public FleetDTO updateFleet(int id, FleetDTO fleetDTO) {
        Optional<Fleet> optionalFleet = fleetRepository.findById(id);
        if (optionalFleet.isEmpty() || "E".equals(optionalFleet.get().getStatus())) {
            return null;
        }

        Fleet fleet = optionalFleet.get();
        fleet.setCorridorCode(fleetDTO.getCorridorCode());
        fleet.setName(fleetDTO.getName());
        fleet.setStatus(fleetDTO.getStatus());

        fleet = fleetRepository.save(fleet);
        return FleetMapper.toDTO(fleet);
    }

    @Override
    public void deleteFleet(int id) {
        Optional<Fleet> optionalFleet = fleetRepository.findById(id);
        if (optionalFleet.isPresent()) {
            Fleet fleet = optionalFleet.get();
            fleet.setStatus("E"); // Marcar como eliminado
            fleetRepository.save(fleet);
        }
    }
}