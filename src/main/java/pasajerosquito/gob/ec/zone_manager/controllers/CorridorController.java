package pasajerosquito.gob.ec.zone_manager.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pasajerosquito.gob.ec.zone_manager.constants.GlobalConstant;
import pasajerosquito.gob.ec.zone_manager.dtos.CorridorDTO;
import pasajerosquito.gob.ec.zone_manager.dtos.http.ListResponse;
import pasajerosquito.gob.ec.zone_manager.services.CorridorService;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5179", allowCredentials = "true") // Habilita CORS para este controlador
@RequestMapping(GlobalConstant.CORRIDOR_PATH)
public class CorridorController {

    private final CorridorService corridorService;

    @GetMapping
    public ListResponse<CorridorDTO> getAll() {
        log.info("{} : getAll", GlobalConstant.CORRIDOR_PATH);
        List<CorridorDTO> corridors = corridorService.getAllCorridors();
        return new ListResponse<>(corridors);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CorridorDTO> getById(@PathVariable int id) {
        log.info("{} : getById, id: {}", GlobalConstant.CORRIDOR_PATH, id);
        CorridorDTO corridor = corridorService.getCorridorById(id);
        return ResponseEntity.ok(corridor);
    }

    @PostMapping
    public ResponseEntity<CorridorDTO> create(@RequestBody CorridorDTO corridorDTO) {
        log.info("{} : create", GlobalConstant.CORRIDOR_PATH);
        CorridorDTO createdCorridor = corridorService.createCorridor(corridorDTO);
        return ResponseEntity.ok(createdCorridor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CorridorDTO> update(@PathVariable int id, @RequestBody CorridorDTO corridorDTO) {
        log.info("{} : update, id: {}", GlobalConstant.CORRIDOR_PATH, id);
        CorridorDTO updatedCorridor = corridorService.updateCorridor(id, corridorDTO);
        return ResponseEntity.ok(updatedCorridor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        log.info("{} : delete (update status to 'E'), id: {}", GlobalConstant.CORRIDOR_PATH, id);
        corridorService.deleteCorridor(id);
        return ResponseEntity.noContent().build();
    }
}
