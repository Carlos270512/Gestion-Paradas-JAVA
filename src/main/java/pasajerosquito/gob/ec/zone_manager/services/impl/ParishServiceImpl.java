package pasajerosquito.gob.ec.zone_manager.services.impl;

import org.springframework.stereotype.Service;
import pasajerosquito.gob.ec.zone_manager.dtos.ParishDTO;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.Parish;
import pasajerosquito.gob.ec.zone_manager.mappers.ParishMapper;
import pasajerosquito.gob.ec.zone_manager.repositories.ParishRepository;
import pasajerosquito.gob.ec.zone_manager.services.ParishService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ParishServiceImpl implements ParishService {

    private final ParishRepository parishRepository;

    public ParishServiceImpl(ParishRepository parishRepository) {
        this.parishRepository = parishRepository;
    }

    @Override
    public List<ParishDTO> getAllParishes() {
        List<Parish> parishes = parishRepository.findAllActive();
        return parishes.stream()
                .map(ParishMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ParishDTO getParishById(int id) {
        Parish parish = parishRepository.findById(id).orElse(null);
        if (parish != null && "E".equals(parish.getStatus())) {
            return null;
        }
        return ParishMapper.toDTO(parish);
    }

    @Override
    public ParishDTO createParish(ParishDTO parishDTO) {
        Parish parish = ParishMapper.toEntity(parishDTO);
        parish = parishRepository.save(parish);
        return ParishMapper.toDTO(parish);
    }

    @Override
    public ParishDTO updateParish(int id, ParishDTO parishDTO) {
        if (!parishRepository.existsById(id)) {
            return null;
        }
        Parish parish = ParishMapper.toEntity(parishDTO);
        parish.setId(id);
        parish = parishRepository.save(parish);
        return ParishMapper.toDTO(parish);
    }

    @Override
    public void deleteParish(int id) {
        Parish parish = parishRepository.findById(id).orElse(null);
        if (parish != null) {
            parish.setStatus("E");
            parishRepository.save(parish);
        }
    }
}