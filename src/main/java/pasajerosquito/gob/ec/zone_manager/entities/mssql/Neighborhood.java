package pasajerosquito.gob.ec.zone_manager.entities.mssql;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;

@Entity
@Getter
@Setter
@Table(name = "brr_barrio")

public class Neighborhood implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "brr_codigo")
    private int id;

    @Column(name = "prr_codigo")
    private int stopCode;

    @Column(name = "brr_nombre")
    private String name;

    @Column(name = "brr_Estado")
    private String status;
}