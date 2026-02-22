package pasajerosquito.gob.ec.zone_manager.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.Fleet;

import java.util.List;
import java.util.Optional;

@Repository
public interface FleetRepository extends JpaRepository<Fleet, Integer> {

    @Query("SELECT f FROM Fleet f WHERE f.status = 'A' AND f.id = ?1")
    Optional<Fleet> findValidById(Integer fleetId);

    @Query("SELECT f FROM Fleet f WHERE f.status <> 'E'")
    List<Fleet> findAllActive();
}