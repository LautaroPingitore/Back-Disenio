package estatica.models.dto.output;

import lombok.Data;
import agregacion.models.entities.CargaOrigen;
import estatica.models.entities.HechoEstatica;

@Data
public class EstaticaHechoOutputDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private ELugarDTO lugar;
    private String fechaAcontecimiento;
    private String fechaCarga;

    public static EstaticaHechoOutputDTO toOutputDTO(HechoEstatica hecho) {
        EstaticaHechoOutputDTO output = new EstaticaHechoOutputDTO();
        output.setId(hecho.getId());
        output.setTitulo(hecho.getTitulo());
        output.setDescripcion(hecho.getDescripcion());
        output.setCategoria(hecho.getCategoria().getNombre());
        output.setLugar(ELugarDTO.from(hecho.getLugar()));
        output.setFechaAcontecimiento(hecho.getFechaAcontecimiento().toString());
        output.setFechaCarga(hecho.getFechaCarga().toString());
        return output;
    }
}
