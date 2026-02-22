package pasajerosquito.gob.ec.zone_manager.mappers;

import pasajerosquito.gob.ec.zone_manager.dtos.StopDTO;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.Stop;

public class StopMapper {

    public static StopDTO toDTO(Stop stop) {
        if (stop == null) {
            return null;
        }

        StopDTO stopDTO = new StopDTO();
        stopDTO.setId(stop.getId());
        stopDTO.setCorridorCode(stop.getCorridorCode());
        stopDTO.setNeighborhoodCode(stop.getNeighborhoodCode());
        stopDTO.setStopOperatorCode(stop.getStopOperatorCode());
        stopDTO.setName(stop.getName());
        stopDTO.setStopType(stop.getStopType());
        stopDTO.setSegment(stop.getSegment());
        stopDTO.setLatitude(stop.getLatitude());
        stopDTO.setLongitude(stop.getLongitude());
        stopDTO.setStatus(stop.getStatus());

        return stopDTO;
    }

    public static Stop toEntity(StopDTO stopDTO) {
        if (stopDTO == null) {
            return null;
        }

        Stop stop = new Stop();
        stop.setId(stopDTO.getId());
        stop.setCorridorCode(stopDTO.getCorridorCode());
        stop.setNeighborhoodCode(stopDTO.getNeighborhoodCode());
        stop.setStopOperatorCode(stopDTO.getStopOperatorCode());
        stop.setName(stopDTO.getName());
        stop.setStopType(stopDTO.getStopType());
        stop.setSegment(stopDTO.getSegment());
        stop.setLatitude(stopDTO.getLatitude());
        stop.setLongitude(stopDTO.getLongitude());
        stop.setStatus(stopDTO.getStatus());

        return stop;
    }
}
