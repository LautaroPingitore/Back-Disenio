package agregacion.models.dto.output;

import agregacion.models.entities.EstadoSolicitud;

import lombok.Data;
import agregacion.models.entities.SolicitudEliminacion;

import java.util.Date;


@Data
public class SolicitudOutputDTO {
    private Long id;
    private String justificacion;
    private HechoAgregacionOutputDTO hecho;
    private EstadoSolicitud estado;
    private Date fechaCreacion;
    private Date fechaResolucion;


    public static SolicitudOutputDTO toOutputDTOSolicitud(SolicitudEliminacion solicitud) {
        SolicitudOutputDTO solicitudOutputDTO = new SolicitudOutputDTO();
        solicitudOutputDTO.setId(solicitud.getId());
        solicitudOutputDTO.setJustificacion(solicitud.getJustificacion());
        solicitudOutputDTO.setEstado(solicitud.getEstado());

        HechoAgregacionOutputDTO hechoOutputDTO = HechoAgregacionOutputDTO.toOutputDTO(solicitud.getHecho());
        solicitudOutputDTO.setHecho(hechoOutputDTO);

        solicitudOutputDTO.setFechaCreacion(solicitudOutputDTO.getFechaCreacion());
        if(solicitud.getFechaResolucion() != null) {
            solicitudOutputDTO.setFechaResolucion(solicitud.getFechaResolucion());
        }
        return solicitudOutputDTO;

    }
}
