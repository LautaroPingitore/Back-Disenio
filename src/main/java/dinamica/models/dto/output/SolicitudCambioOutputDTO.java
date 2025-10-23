package dinamica.models.dto.output;

import dinamica.models.dto.DMultimediaDTO;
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
    private DLugarOutputDTO lugar;
    private Date fechaAcontecimiento;
    private List<DMultimediaDTO> multimedia;
    private Boolean resuelta;

    public static SolicitudCambioOutputDTO from(SolicitudCambio solicitud) {
        SolicitudCambioOutputDTO dto = new SolicitudCambioOutputDTO();
        dto.setId(solicitud.getId());
        dto.setIdHecho(solicitud.getHecho().getId());
        if(solicitud.getTitulo() != null) dto.setTitulo(solicitud.getTitulo());
        if(solicitud.getDescripcion() != null) dto.setDescripcion(solicitud.getDescripcion());
        if(solicitud.getCategoria() != null) dto.setCategoria(solicitud.getCategoria().getNombre());
        if(solicitud.getLugar() != null) dto.setLugar(DLugarOutputDTO.from(solicitud.getLugar()));
        if(solicitud.getFechaAcontecimiento() != null) dto.setFechaAcontecimiento(solicitud.getFechaAcontecimiento());
        if(solicitud.getMultimedia() != null) {
            dto.setMultimedia(solicitud.getMultimedia().stream()
                    .map(DMultimediaDTO::from)
                    .collect(Collectors.toList()));
        }
        dto.setResuelta(solicitud.getResuelta());
        return dto;
    }
}