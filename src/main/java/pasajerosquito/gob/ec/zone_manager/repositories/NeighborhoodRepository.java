package pasajerosquito.gob.ec.zone_manager.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.Neighborhood;

import java.util.List;
import java.util.Optional;

@Repository
public interface NeighborhoodRepository extends JpaRepository<Neighborhood, Integer> {

    @Query("SELECT n FROM Neighborhood n WHERE n.status = 'A' AND n.id = ?1")
    Optional<Neighborhood> findValidById(Integer neighborhoodId);

    @Query("SELECT n FROM Neighborhood n WHERE n.status <> 'E'")
    List<Neighborhood> findAllActive();
}