// src/main/java/pasajerosquito/gob/ec/zone_manager/controllers/StopController.java
package pasajerosquito.gob.ec.zone_manager.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pasajerosquito.gob.ec.zone_manager.constants.GlobalConstant;
import pasajerosquito.gob.ec.zone_manager.dtos.StopDTO;
import pasajerosquito.gob.ec.zone_manager.services.StopService;

import java.util.List;

@RestController
@RequestMapping(GlobalConstant.STOP_PATH) // Usar la constante STOP_PATH
public class StopController {

    @Autowired
    private StopService stopService;

    @GetMapping
    public ResponseEntity<List<StopDTO>> getAllStops() {
        List<StopDTO> stops = stopService.getAllStops();
        return ResponseEntity.ok(stops);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StopDTO> getStopById(@PathVariable int id) {
        StopDTO stop = stopService.getStopById(id);
        if (stop == null) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.ok(stop);
    }

    @PostMapping
    public ResponseEntity<StopDTO> createStop(@RequestBody StopDTO stopDTO) {
        StopDTO createdStop = stopService.createStop(stopDTO);
        return ResponseEntity.ok(createdStop);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StopDTO> updateStop(@PathVariable int id, @RequestBody StopDTO stopDTO) {
        StopDTO updatedStop = stopService.updateStop(id, stopDTO);
        if (updatedStop == null) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.ok(updatedStop);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStop(@PathVariable int id) {
        stopService.deleteStop(id);
        return ResponseEntity.noContent().build();
    }
}