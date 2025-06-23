package models.dtos.output.estatica;

import lombok.Data;
import models.entities.Commons.CargaOrigen;
import models.entities.Estatica.HechoEstatica;

@Data
public class EstaticaHechoOutputDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private String coordenadas;
    private String fechaAcontecimiento;
    private String fechaCarga;
    private CargaOrigen cargaOrigen;

    public static EstaticaHechoOutputDTO toOutputDTO(HechoEstatica hecho) {
        EstaticaHechoOutputDTO output = new EstaticaHechoOutputDTO();
        output.setId(hecho.getId());
        output.setTitulo(hecho.getTitulo());
        output.setDescripcion(hecho.getDescripcion());
        output.setCategoria(hecho.getCategoria().getNombre());
        output.setCoordenadas(hecho.getCoordenadas().toString());
        output.setFechaAcontecimiento(hecho.getFechaAcontecimiento().toString());
        output.setFechaCarga(hecho.getFechaCarga().toString());
        output.setCargaOrigen(hecho.getCargaOrigen());
        return output;
    }
}
