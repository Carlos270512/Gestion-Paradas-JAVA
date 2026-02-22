package pasajerosquito.gob.ec.zone_manager.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParishDTO {
    private int id;
    private int adminCode;
    private String name;
    private String status;
}