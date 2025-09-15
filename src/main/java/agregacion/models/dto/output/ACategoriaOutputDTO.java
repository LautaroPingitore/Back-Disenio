package agregacion.models.dto.output;

import agregacion.models.entities.CategoriaA;
import lombok.Data;

@Data
public class ACategoriaOutputDTO {
    private Long id;
    private String nombre;

    public static ACategoriaOutputDTO from(CategoriaA categoria) {
        ACategoriaOutputDTO dto = new ACategoriaOutputDTO();
        dto.setId(categoria.getId());
        dto.setNombre(categoria.getNombre());
        return dto;
    }
}
