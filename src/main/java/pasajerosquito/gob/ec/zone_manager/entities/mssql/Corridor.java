package pasajerosquito.gob.ec.zone_manager.entities.mssql;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="crr_corredor")
public class Corridor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="crr_codigo")
    private int id;

    @Column(name="crr_nombre")
    private String name;

    @Column(name="crr_estado", nullable = false, length = 1)
    private String status = "A";
}
