package pasajerosquito.gob.ec.zone_manager.dtos;

import java.io.Serializable;

public record NeighborhoodDTO (
        Integer id,
        Integer stopCode,
        String name,
        String status
) implements Serializable {
}