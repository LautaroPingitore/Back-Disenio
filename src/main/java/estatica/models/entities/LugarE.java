package estatica.models.entities;

import dinamica.models.entities.HechoDinamica;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class LugarE {
    private Long id;
    private Long latitud;
    private Long longitud;
    private String localidad;
    private String ciudad;
    private String provincia;
}

