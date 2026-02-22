package pasajerosquito.gob.ec.zone_manager.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import pasajerosquito.gob.ec.zone_manager.dtos.http.ListResponse;
import org.springframework.web.bind.annotation.*;
import pasajerosquito.gob.ec.zone_manager.dtos.NeighborhoodDTO;
import pasajerosquito.gob.ec.zone_manager.constants.GlobalConstant;
import pasajerosquito.gob.ec.zone_manager.services.NeighborhoodService;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5179", allowCredentials = "true") // Enable CORS

@RequestMapping(GlobalConstant.NEIGBORHOOD_PATH)
public class NeighborhoodController {

    private final NeighborhoodService neighborhoodService;

    @GetMapping
    public ListResponse<NeighborhoodDTO> getAll() {
        log.info("{} : getAll", GlobalConstant.NEIGBORHOOD_PATH);
        return new ListResponse<>(neighborhoodService.getAllCached());
    }

    @GetMapping("/active")
    public ListResponse<NeighborhoodDTO> getAllActive() {
        log.info("{} : getAllActive", GlobalConstant.NEIGBORHOOD_PATH);
        return new ListResponse<>(neighborhoodService.getAllActiveCached());
    }

    @GetMapping("/{id}")
    public NeighborhoodDTO getById(@PathVariable int id) {
        log.info("{} : getById, id: {}", GlobalConstant.NEIGBORHOOD_PATH, id);
        return neighborhoodService.getById(id);
    }

    @PostMapping
    public ResponseEntity<NeighborhoodDTO> createNeighborhood(@RequestBody NeighborhoodDTO neighborhoodDTO) {
        log.info("{} : createNeighborhood", GlobalConstant.NEIGBORHOOD_PATH);
        NeighborhoodDTO createdNeighborhood = neighborhoodService.createNeighborhood(neighborhoodDTO);
        return ResponseEntity.ok(createdNeighborhood);
    }

    @PutMapping("/{id}")
    public ResponseEntity<NeighborhoodDTO> updateNeighborhood(@PathVariable int id, @RequestBody NeighborhoodDTO neighborhoodDTO) {
        log.info("{} : updateNeighborhood, id: {}", GlobalConstant.NEIGBORHOOD_PATH, id);
        NeighborhoodDTO updatedNeighborhood = neighborhoodService.updateNeighborhood(id, neighborhoodDTO);
        if (updatedNeighborhood == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedNeighborhood);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNeighborhood(@PathVariable int id) {
        log.info("{} : deleteNeighborhood, id: {}", GlobalConstant.NEIGBORHOOD_PATH, id);
        neighborhoodService.deleteNeighborhood(id);
        return ResponseEntity.noContent().build();
    }
}