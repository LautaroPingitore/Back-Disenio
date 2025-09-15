package estatica.models.entities;

import dinamica.models.entities.CiudadD;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class LocalidadE {
    private String id;

    private String nombre;

    private CiudadE ciudad;
}
