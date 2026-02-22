package pasajerosquito.gob.ec.zone_manager.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FleetDTO {
    private int id;
    private int corridorCode;
    private String name;
    private String status;
}
