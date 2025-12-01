package agregacion.models.dto.output;

import agregacion.models.dto.LugarDTO;
import agregacion.models.dto.MultimediaDTO;
import agregacion.models.entities.Coleccion;
import agregacion.models.entities.EtiquetaA;
import agregacion.models.entities.HechoAgregacion;
import lombok.Data;

import java.sql.Date;
import java.util.List;

@Data
public class HechoAgregacionOutputDTO {
    private Long idHecho;
    private Long idFuente;
    private String titulo;
    private String descripcion;
    private String categoria;
    private LugarDTO lugar;
    private Date fechaAcontecimiento;
    private Date fechaCarga;
    private List<String> etiquetas;
    private List<MultimediaDTO> multimedia;
    private String cargaOrigen;
    private Long idUsuario;
    private Boolean anonimo;
    private List<String> coleccionesEnLasQueEsta;

    public static HechoAgregacionOutputDTO toOutputDTO(HechoAgregacion hecho) {
        HechoAgregacionOutputDTO hechoAgregacionOutputDTO = new HechoAgregacionOutputDTO();
        hechoAgregacionOutputDTO.setIdHecho(hecho.getId());
        hechoAgregacionOutputDTO.setIdFuente(hecho.getIdFuente());
        hechoAgregacionOutputDTO.setTitulo(hecho.getTitulo());
        hechoAgregacionOutputDTO.setDescripcion(hecho.getDescripcion());
        hechoAgregacionOutputDTO.setCategoria(hecho.getCategoria());

        if(hecho.getLugar() != null) {
            hechoAgregacionOutputDTO.setLugar(LugarDTO.from(hecho.getLugar()));
        }

        hechoAgregacionOutputDTO.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
        hechoAgregacionOutputDTO.setFechaCarga(hecho.getFechaCarga());

        if(hecho.getEtiquetas() != null && !hecho.getEtiquetas().isEmpty()) {
            hechoAgregacionOutputDTO.setEtiquetas(hecho.getEtiquetas().stream().map(EtiquetaA::getNombre).toList());
        }
        if(hecho.getMultimedia() != null && !hecho.getMultimedia().isEmpty()) {
            hechoAgregacionOutputDTO.setMultimedia(hecho.getMultimedia().stream().map(MultimediaDTO::from).toList());
        }

        if(hecho.getIdUsuario() != null) {
            hechoAgregacionOutputDTO.setIdUsuario(hecho.getIdUsuario());
        }

        hechoAgregacionOutputDTO.setAnonimo(hecho.getAnonimo());
        hechoAgregacionOutputDTO.setCargaOrigen(hecho.getCargaOrigen().toString());
        hechoAgregacionOutputDTO.setColeccionesEnLasQueEsta(hecho.getColeccionesEnLasQueEsta().stream().map(Coleccion::getId).toList());

        return hechoAgregacionOutputDTO;
    }
}
