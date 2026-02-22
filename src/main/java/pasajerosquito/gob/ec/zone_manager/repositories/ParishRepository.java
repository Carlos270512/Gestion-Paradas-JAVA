package pasajerosquito.gob.ec.zone_manager.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pasajerosquito.gob.ec.zone_manager.entities.mssql.Parish;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParishRepository extends JpaRepository<Parish, Integer> {

    @Query("SELECT p FROM Parish p WHERE p.status = 'A' AND p.id = ?1")
    Optional<Parish> findValidById(Integer parishId);

    @Query("SELECT p FROM Parish p WHERE p.status <> 'E'")
    List<Parish> findAllActive();
}