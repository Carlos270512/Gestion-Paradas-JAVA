package pasajerosquito.gob.ec.zone_manager.dtos;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StopDTO {
    private int id;
    private int corridorCode;
    private int neighborhoodCode;
    private String stopOperatorCode;
    private String name;
    private String stopType;
    private String segment;
    private String latitude;
    private String longitude;
    private String status;
}
