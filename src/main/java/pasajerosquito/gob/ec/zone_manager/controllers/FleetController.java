package pasajerosquito.gob.ec.zone_manager.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pasajerosquito.gob.ec.zone_manager.constants.GlobalConstant;
import pasajerosquito.gob.ec.zone_manager.dtos.FleetDTO;
import pasajerosquito.gob.ec.zone_manager.services.FleetService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5179", allowCredentials = "true") // Enable CORS
@RequestMapping(GlobalConstant.FLEET_PATH)
public class FleetController {

    @Autowired
    private FleetService fleetService;

    @GetMapping
    public ResponseEntity<List<FleetDTO>> getAllFleets() {
        List<FleetDTO> fleets = fleetService.getAllFleets();
        return ResponseEntity.ok(fleets);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FleetDTO> getFleetById(@PathVariable int id) {
        FleetDTO fleet = fleetService.getFleetById(id);
        if (fleet == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(fleet);
    }

    @PostMapping
    public ResponseEntity<FleetDTO> createFleet(@RequestBody FleetDTO fleetDTO) {
        FleetDTO createdFleet = fleetService.createFleet(fleetDTO);
        return ResponseEntity.ok(createdFleet);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FleetDTO> updateFleet(@PathVariable int id, @RequestBody FleetDTO fleetDTO) {
        FleetDTO updatedFleet = fleetService.updateFleet(id, fleetDTO);
        if (updatedFleet == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedFleet);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFleet(@PathVariable int id) {
        fleetService.deleteFleet(id);
        return ResponseEntity.noContent().build();
    }
}