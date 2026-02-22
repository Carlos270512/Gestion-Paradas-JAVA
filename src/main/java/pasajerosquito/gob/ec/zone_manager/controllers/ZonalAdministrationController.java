package pasajerosquito.gob.ec.zone_manager.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pasajerosquito.gob.ec.zone_manager.constants.GlobalConstant;
import pasajerosquito.gob.ec.zone_manager.dtos.ZonalAdministrationDTO;
import pasajerosquito.gob.ec.zone_manager.services.ZonalAdministrationService;

import java.util.List;

@RestController
@RequestMapping(GlobalConstant.ZONAL_ADMINISTRATION_PATH) // Usar la constante ZONAL_ADMINISTRATION_PATH
public class ZonalAdministrationController {

    @Autowired
    private ZonalAdministrationService zonalAdministrationService;

    @GetMapping
    public ResponseEntity<List<ZonalAdministrationDTO>> getAllZonalAdministrations() {
        List<ZonalAdministrationDTO> zonalAdministrations = zonalAdministrationService.getAllZonalAdministrations();
        return ResponseEntity.ok(zonalAdministrations);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ZonalAdministrationDTO> getZonalAdministrationById(@PathVariable int id) {
        ZonalAdministrationDTO zonalAdministration = zonalAdministrationService.getZonalAdministrationById(id);
        if (zonalAdministration == null) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.ok(zonalAdministration);
    }

    @PostMapping
    public ResponseEntity<ZonalAdministrationDTO> createZonalAdministration(@RequestBody ZonalAdministrationDTO zonalAdministrationDTO) {
        ZonalAdministrationDTO createdZonalAdministration = zonalAdministrationService.createZonalAdministration(zonalAdministrationDTO);
        return ResponseEntity.ok(createdZonalAdministration);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ZonalAdministrationDTO> updateZonalAdministration(@PathVariable int id, @RequestBody ZonalAdministrationDTO zonalAdministrationDTO) {
        ZonalAdministrationDTO updatedZonalAdministration = zonalAdministrationService.updateZonalAdministration(id, zonalAdministrationDTO);
        if (updatedZonalAdministration == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedZonalAdministration);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteZonalAdministration(@PathVariable int id) {
        zonalAdministrationService.deleteZonalAdministration(id);
        return ResponseEntity.noContent().build();
    }
}