package __RecuperacionPOO.__RecuperacionPOO.Entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.autoconfigure.web.WebProperties;

import java.util.Date;

@Entity
@Table (name = "ACTORES")
@Getter @Setter
public class ActoresEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_actores")
    @SequenceGenerator(name = "seq_actores", sequenceName = "seq_actores", allocationSize = 1)
    @Column(name = "ACTOR_ID")
    private Long actoresID;

    @NotBlank (message = "no puede estar vacio")
    @Column (name = "NOMBRE")
    private String nombre;

    @Column (name = "FECHA_NACIMIENTO")
    @NotNull (message = "La fecha de nacimiento no puede ser nula")
    private Date Fecha_Nacimiento;

    @Column (name = "NACIONALIDAD")
    @NotBlank (message = "No puede estar vacia")
    private String Nacionalidad;

    @Column (name = "PREMIOS_OSCAR")
    @NotNull (message = "No puede ser nulo")
    private Long Premios_Oscar;

    @Column (name = "SITIO_WEB")
    @NotBlank (message = "No puede estar vacio")
    private String Sitio_Web;

}
