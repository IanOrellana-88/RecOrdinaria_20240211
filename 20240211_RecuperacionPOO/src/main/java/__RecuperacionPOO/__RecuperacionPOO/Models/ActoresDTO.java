package __RecuperacionPOO.__RecuperacionPOO.Models;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.apache.logging.log4j.message.Message;

import java.util.Date;

@ToString @EqualsAndHashCode
@Getter @Setter
public class ActoresDTO {

    private Long id;


    @NotBlank (message = "El Nombre no puede ser nulo")
    @Size (min = 3, message = "Debe tener minimo 2 caracteres")
    @Size (max = 100, message = "Maximo 100 caracteres")
    private String Nombre;


    @NotNull (message = "La fecha de nacimiento no puede ser nula")
    private Date Fecha_Nacimiento;

    @NotBlank (message = "No puede estar vacia")
    private String Nacionalidad;

    @NotNull (message = "No puede ser nulo")
    private Long Premios_Oscar;

    @NotBlank (message = "No puede estar vacio")
    private String Sitio_Web;

}
