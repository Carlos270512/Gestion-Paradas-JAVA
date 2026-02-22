package pasajerosquito.gob.ec.zone_manager.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.Stop;

import java.util.List;
import java.util.Optional;

@Repository
public interface StopRepository extends JpaRepository<Stop, Integer> {

    @Query("SELECT s FROM Stop s WHERE s.status = 'A' AND s.id = ?1")
    Optional<Stop> findValidById(Integer stopId);

    @Query("SELECT s FROM Stop s WHERE s.status <> 'E'")
    List<Stop> findAllActive();
}
