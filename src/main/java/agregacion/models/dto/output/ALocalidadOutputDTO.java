package agregacion.models.dto.output;

import agregacion.models.dto.output.ACiudadOutputDTO;
import agregacion.models.entities.LocalidadA;
import lombok.Data;

@Data
public class ALocalidadOutputDTO {
    private String id;
    private String nombre;
    private ACiudadOutputDTO ciudad;

    public static agregacion.models.dto.output.ALocalidadOutputDTO from(LocalidadA l) {
        var output = new agregacion.models.dto.output.ALocalidadOutputDTO();
        output.setId(l.getId());
        output.setNombre(l.getNombre());
        output.setCiudad(ACiudadOutputDTO.from(l.getCiudad()));
        return output;
    }
}
