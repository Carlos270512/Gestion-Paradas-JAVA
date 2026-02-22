package pasajerosquito.gob.ec.zone_manager.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.Corridor;

import java.util.List;
import java.util.Optional;

@Repository
public interface CorridorRepository extends JpaRepository<Corridor, Integer> {

    @Query("SELECT c FROM Corridor c WHERE c.status = 'A' AND c.id = ?1")
    Optional<Corridor> findValidById(Integer corridorId);

    @Query("SELECT c FROM Corridor c WHERE c.status <> 'E'")
    List<Corridor> findAllActive();
}