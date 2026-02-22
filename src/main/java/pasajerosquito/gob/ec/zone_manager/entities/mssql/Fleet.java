package pasajerosquito.gob.ec.zone_manager.entities.mssql;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "flt_flota")
public class Fleet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "flt_codigo")
    private int id;

    @Column(name = "crr_codigo")
    private int corridorCode;

    @Column(name = "flt_nombre")
    private String name;

    @Column(name = "flt_estado")
    private String status;
}