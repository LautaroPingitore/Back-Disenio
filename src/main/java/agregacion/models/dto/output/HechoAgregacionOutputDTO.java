package agregacion.models.dto.output;

import agregacion.models.entities.Coleccion;
import lombok.Data;
import Z_deprecados.dto.CoordenadasDTO;
import agregacion.models.dto.AMultimediaDTO;
import Z_deprecados.dto.output.CiudadOutputDTO;
import agregacion.models.entities.HechoAgregacion;
import agregacion.models.entities.EtiquetaA;

import java.util.Date;
import java.util.List;

@Data
public class HechoAgregacionOutputDTO {
    private Long idHecho;
    private String titulo;
    private String descripcion;
    private String categoria;
    private ALugarOutputDTO lugar;
    private Date fechaAcontecimiento;
    private Date fechaCarga;
    private List<String> etiquetas;
    private List<AMultimediaDTO> multimedia;
    private String cargaOrigen;
    private List<String> coleccionesEnLasQueEsta;

    public static HechoAgregacionOutputDTO toOutputDTO(HechoAgregacion hecho) {
        HechoAgregacionOutputDTO hechoAgregacionOutputDTO = new HechoAgregacionOutputDTO();
        hechoAgregacionOutputDTO.setIdHecho(hecho.getId());
        hechoAgregacionOutputDTO.setTitulo(hecho.getTitulo());
        hechoAgregacionOutputDTO.setDescripcion(hecho.getDescripcion());
        hechoAgregacionOutputDTO.setCategoria(hecho.getCategoria().getNombre());

        if(hecho.getLugar() != null) {
            hechoAgregacionOutputDTO.setLugar(ALugarOutputDTO.from(hecho.getLugar()));
        }

        hechoAgregacionOutputDTO.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
        hechoAgregacionOutputDTO.setFechaCarga(hecho.getFechaCarga());

        if(hecho.getEtiquetas() != null && !hecho.getEtiquetas().isEmpty()) {
            hechoAgregacionOutputDTO.setEtiquetas(hecho.getEtiquetas().stream().map(EtiquetaA::getNombre).toList());
        }
        if(hecho.getMultimedia() != null && !hecho.getMultimedia().isEmpty()) {
            hechoAgregacionOutputDTO.setMultimedia(hecho.getMultimedia().stream().map(AMultimediaDTO::from).toList());
        }

        hechoAgregacionOutputDTO.setCargaOrigen(hecho.getCargaOrigen().toString());
        hechoAgregacionOutputDTO.setColeccionesEnLasQueEsta(hecho.getColeccionesEnLasQueEsta().stream().map(Coleccion::getId).toList());

        return hechoAgregacionOutputDTO;
    }
}
