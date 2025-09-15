package dinamica.models.dto.output;

import dinamica.models.entities.LocalidadD;
import lombok.Data;

@Data
public class DLocalidadOutputDTO {
    private String id;
    private String nombre;
    private DCiudadOutputDTO ciudad;

    public static DLocalidadOutputDTO from(LocalidadD l) {
        var output = new DLocalidadOutputDTO();
        output.setId(l.getId());
        output.setNombre(l.getNombre());
        output.setCiudad(DCiudadOutputDTO.from(l.getCiudad()));
        return output;
    }
}
