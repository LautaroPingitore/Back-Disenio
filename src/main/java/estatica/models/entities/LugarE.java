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
    private Double latitud;
    private Double longitud;
    private String localidad;
    private String ciudad;
    private String provincia;

    public void limpiarLugar() {
        if(this.provincia == null) this.provincia = "Desconocida";
        if(this.ciudad == null) this.ciudad = "Desconocida";
        if(this.localidad == null) this.localidad = "Desconocida";
    }
}

