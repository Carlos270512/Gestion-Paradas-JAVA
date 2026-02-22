package pasajerosquito.gob.ec.zone_manager.entities.mssql;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "adm_administracion_zonal")
public class ZonalAdministration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "adm_codigo")
    private int id;

    @Column(name = "adm_nombre")
    private String name;

    @Column(name = "adm_municipio")
    private String municipality;

    @Column(name = "adm_estado")
    private String status;
}