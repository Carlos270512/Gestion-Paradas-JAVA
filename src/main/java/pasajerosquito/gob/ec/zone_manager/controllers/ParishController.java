package pasajerosquito.gob.ec.zone_manager.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pasajerosquito.gob.ec.zone_manager.constants.GlobalConstant;
import pasajerosquito.gob.ec.zone_manager.dtos.ParishDTO;
import pasajerosquito.gob.ec.zone_manager.services.ParishService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5179", allowCredentials = "true") // Enable CORS
@RequestMapping(GlobalConstant.PARISH_PATH) // Usar la constante PARISH_PATH
public class ParishController {

    @Autowired
    private ParishService parishService;

    @GetMapping
    public ResponseEntity<List<ParishDTO>> getAllParishes() {
        List<ParishDTO> parishes = parishService.getAllParishes();
        return ResponseEntity.ok(parishes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParishDTO> getParishById(@PathVariable int id) {
        ParishDTO parish = parishService.getParishById(id);
        if (parish == null) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.ok(parish);
    }

    @PostMapping
    public ResponseEntity<ParishDTO> createParish(@RequestBody ParishDTO parishDTO) {
        ParishDTO createdParish = parishService.createParish(parishDTO);
        return ResponseEntity.ok(createdParish);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParishDTO> updateParish(@PathVariable int id, @RequestBody ParishDTO parishDTO) {
        ParishDTO updatedParish = parishService.updateParish(id, parishDTO);
        if (updatedParish == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedParish);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteParish(@PathVariable int id) {
        parishService.deleteParish(id);
        return ResponseEntity.noContent().build();
    }
}