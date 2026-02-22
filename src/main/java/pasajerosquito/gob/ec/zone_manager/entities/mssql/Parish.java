package pasajerosquito.gob.ec.zone_manager.entities.mssql;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "prr_parroquia")
public class Parish {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prr_codigo")
    private int id;

    @Column(name = "adm_codigo")
    private int adminCode;

    @Column(name = "prr_nombre")
    private String name;

    @Column(name = "prr_estado")
    private String status;
}