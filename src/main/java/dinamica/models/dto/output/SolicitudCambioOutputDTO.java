package dinamica.models.dto.output;

import dinamica.models.dto.DMultimediaDTO;
import dinamica.models.entities.EtiquetaD;
import lombok.Data;
import dinamica.models.entities.SolicitudCambio;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class SolicitudCambioOutputDTO {
    private Long id;
    private Long idHecho;
    private String titulo;
    private String descripcion;
    private String categoria;
    private DCiudadOutputDTO ciudad;
    private Date fechaAcontecimiento;
    private List<String> etiquetas;
    private List<DMultimediaDTO> multimedia;
    private Boolean resuelta;

    public static SolicitudCambioOutputDTO toOutputDTO(SolicitudCambio solicitud) {
        SolicitudCambioOutputDTO dto = new SolicitudCambioOutputDTO();
        dto.setId(solicitud.getId());
        dto.setIdHecho(solicitud.getHecho().getId());
        dto.setTitulo(solicitud.getTitulo());
        dto.setDescripcion(solicitud.getDescripcion());
        dto.setCategoria(solicitud.getCategoria().getNombre());
        dto.setCiudad(DCiudadOutputDTO.from(solicitud.getCiudad()));
        dto.setFechaAcontecimiento(solicitud.getFechaAcontecimiento());
        dto.setEtiquetas(solicitud.getEtiquetas().stream()
                .map(EtiquetaD::getNombre)
                .collect(Collectors.toList()));
        dto.setMultimedia(solicitud.getMultimedia().stream()
                .map(DMultimediaDTO::from)
                .collect(Collectors.toList()));
        dto.setResuelta(solicitud.getResuelta());
        return dto;
    }
}