package estatica.models.dto.output;

import lombok.Data;
import agregacion.models.entities.CargaOrigen;
import estatica.models.entities.HechoEstatica;

import java.sql.Date;

@Data
public class EstaticaHechoOutputDTO {
    private String titulo;
    private String descripcion;
    private String categoria;
    private ELugarDTO lugar;
    private Date fechaAcontecimiento;
    private Date fechaCarga;

    public static EstaticaHechoOutputDTO toOutputDTO(HechoEstatica hecho) {
        EstaticaHechoOutputDTO output = new EstaticaHechoOutputDTO();
        output.setTitulo(hecho.getTitulo());
        output.setDescripcion(hecho.getDescripcion());
        output.setCategoria(hecho.getCategoria().getNombre());
        output.setLugar(ELugarDTO.from(hecho.getLugar()));
        output.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
        output.setFechaCarga(hecho.getFechaCarga());
        return output;
    }
}
