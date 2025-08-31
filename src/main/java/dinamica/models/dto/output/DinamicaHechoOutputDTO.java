package dinamica.models.dto.output;

import dinamica.models.dto.DMultimediaDTO;
import lombok.Data;
import dinamica.models.entities.HechoDinamica;
import dinamica.models.entities.EtiquetaD;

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
    private List<String> etiquetas;
    private UsuarioOutputDTO usuario;
    private List<DMultimediaDTO> multimedia;

    static public DinamicaHechoOutputDTO from(HechoDinamica hecho) {
        DinamicaHechoOutputDTO output = new DinamicaHechoOutputDTO();
        output.setId(hecho.getId());
        output.setTitulo(hecho.getTitulo());
        output.setDescripcion(hecho.getDescripcion());
        output.setCategoria(hecho.getCategoria().getNombre());
        output.setLugar(DLugarOutputDTO.from(hecho.getLugar()));
        output.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
        output.setFechaCarga(hecho.getFechaCarga());
        output.setEtiquetas(hecho.getEtiquetas().stream().map(EtiquetaD::getNombre).toList());
        if(hecho.getUsuario() != null && !hecho.getUsuarioAnonimo()) {
            output.setUsuario(UsuarioOutputDTO.toOutputDTO(hecho.getUsuario()));
        } else {
            output.setUsuario(null);
        }
        output.setMultimedia(hecho.getMultimedia().stream().map(DMultimediaDTO::from).toList());
        return output;
    }
}
