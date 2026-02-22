package pasajerosquito.gob.ec.zone_manager.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pasajerosquito.gob.ec.zone_manager.dtos.ZonalAdministrationDTO;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.ZonalAdministration;
import pasajerosquito.gob.ec.zone_manager.mappers.ZonalAdministrationMapper;
import pasajerosquito.gob.ec.zone_manager.repositories.ZonalAdministrationRepository;
import pasajerosquito.gob.ec.zone_manager.services.ZonalAdministrationService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ZonalAdministrationServiceImpl implements ZonalAdministrationService {

    @Autowired
    private ZonalAdministrationRepository zonalAdministrationRepository;

    @Override
    public List<ZonalAdministrationDTO> getAllZonalAdministrations() {
        List<ZonalAdministration> zonalAdministrations = zonalAdministrationRepository.findAllActive();
        return zonalAdministrations.stream()
                .map(ZonalAdministrationMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ZonalAdministrationDTO getZonalAdministrationById(int id) {
        ZonalAdministration zonalAdministration = zonalAdministrationRepository.findById(id).orElse(null);
        if (zonalAdministration != null && "E".equals(zonalAdministration.getStatus())) {
            return null;
        }
        return ZonalAdministrationMapper.toDTO(zonalAdministration);
    }

    @Override
    public ZonalAdministrationDTO createZonalAdministration(ZonalAdministrationDTO zonalAdministrationDTO) {
        ZonalAdministration zonalAdministration = ZonalAdministrationMapper.toEntity(zonalAdministrationDTO);
        zonalAdministration = zonalAdministrationRepository.save(zonalAdministration);
        return ZonalAdministrationMapper.toDTO(zonalAdministration);
    }

    @Override
    public ZonalAdministrationDTO updateZonalAdministration(int id, ZonalAdministrationDTO zonalAdministrationDTO) {
        if (!zonalAdministrationRepository.existsById(id)) {
            return null;
        }
        ZonalAdministration zonalAdministration = ZonalAdministrationMapper.toEntity(zonalAdministrationDTO);
        zonalAdministration.setId(id);
        zonalAdministration = zonalAdministrationRepository.save(zonalAdministration);
        return ZonalAdministrationMapper.toDTO(zonalAdministration);
    }

    @Override
    public void deleteZonalAdministration(int id) {
        ZonalAdministration zonalAdministration = zonalAdministrationRepository.findById(id).orElse(null);
        if (zonalAdministration != null) {
            zonalAdministration.setStatus("E");
            zonalAdministrationRepository.save(zonalAdministration);
        }
    }
}