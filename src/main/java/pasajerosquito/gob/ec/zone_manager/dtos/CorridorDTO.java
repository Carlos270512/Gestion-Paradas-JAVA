package pasajerosquito.gob.ec.zone_manager.dtos;

import lombok.Getter;
import lombok.Setter;
import java.io.Serializable;

@Getter
@Setter
public class CorridorDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String status;
}
