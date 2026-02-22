package pasajerosquito.gob.ec.zone_manager.entities.mssql;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "prd_parada")
public class Stop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prd_codigo")
    private int id;

    @Column(name = "crr_codigo")
    private int corridorCode;

    @Column(name = "brr_codigo")
    private int neighborhoodCode;

    @Column(name = "prd_codigo_op")
    private String stopOperatorCode;

    @Column(name = "prd_nombre")
    private String name;

    @Column(name = "prd_tipo_parada")
    private String stopType;

    @Column(name = "prd_segmento")
    private String segment;

    @Column(name = "prd_latitud")
    private String latitude;

    @Column(name = "prd_longitud")
    private String longitude;

    @Column(name = "prd_estado")
    private String status;
}
