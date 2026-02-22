package pasajerosquito.gob.ec.zone_manager.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ZonalAdministrationDTO {
    private int id;
    private String name;
    private String municipality;
    private String status;
}