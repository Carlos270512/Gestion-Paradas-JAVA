package pasajerosquito.gob.ec.zone_manager.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.ZonalAdministration;

import java.util.List;
import java.util.Optional;

@Repository
public interface ZonalAdministrationRepository extends JpaRepository<ZonalAdministration, Integer> {

    @Query("SELECT z FROM ZonalAdministration z WHERE z.status = 'A' AND z.id = ?1")
    Optional<ZonalAdministration> findValidById(Integer id);

    @Query("SELECT z FROM ZonalAdministration z WHERE z.status <> 'E'")
    List<ZonalAdministration> findAllActive();
}