package dinamica.models.dto.output;

import dinamica.models.dto.DMultimediaDTO;
import lombok.Data;
import dinamica.models.entities.HechoDinamica;

import java.util.Date;
import java.util.List;

@Data
public class DinamicaHechoOutputDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private DLugarOutputDTO lugar;
    private Date fechaAcontecimiento;
    private Date fechaCarga;
    private Long idUsuario;
    private String nombreUsuario;
    private Long usuarioId;
    private Boolean anonimo;
    private List<DMultimediaDTO> multimedia;
    private Boolean nuevo;

    static public DinamicaHechoOutputDTO from(HechoDinamica hecho) {
        DinamicaHechoOutputDTO output = new DinamicaHechoOutputDTO();
        output.setId(hecho.getId());
        output.setTitulo(hecho.getTitulo());
        output.setDescripcion(hecho.getDescripcion());
        output.setCategoria(hecho.getCategoria().getNombre());
        output.setLugar(DLugarOutputDTO.from(hecho.getLugar()));
        output.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
        output.setFechaCarga(hecho.getFechaCarga());
        if(hecho.getUsuario() != null && !hecho.getUsuarioAnonimo()) {
            output.setNombreUsuario(hecho.getUsuario().getNombreUsuario());
        } else {
            output.setNombreUsuario(null);
        }
        output.setMultimedia(hecho.getMultimedia().stream().map(DMultimediaDTO::from).toList());
        return output;
    }
}
