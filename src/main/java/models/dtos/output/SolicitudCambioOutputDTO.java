package models.dtos.output;

import lombok.Data;
import models.dtos.LugarDTO;
import models.entities.Etiqueta;
import models.entities.Hecho;
import models.entities.SolicitudCambio;

import java.util.List;
import java.util.Optional;


@Data
public class SolicitudCambioOutputDTO {
    private Long idHecho;
    private Long idSolicitud;
    private Optional<String> titulo;
    private Optional<String> descripcion;
    private Optional<Long> idCategoria;
    private Optional<LugarDTO> lugar;
    private Optional<String> fechaAcontecimiento;
    private Optional<List<Long>> idEtiquetas;
    private Optional<List<String>> archivosMultimedia;


    public static SolicitudCambioOutputDTO toOutputDTO(SolicitudCambio solicitud) {
        SolicitudCambioOutputDTO solicitudCambioOutputDTO = new SolicitudCambioOutputDTO();
        solicitudCambioOutputDTO.setIdHecho(solicitud.getIdHecho());
        solicitudCambioOutputDTO.setIdSolicitud(solicitud.getId());
        solicitudCambioOutputDTO.setDescripcion(solicitud.getDescripcion());



        solicitudCambioOutputDTO.setTitulo(solicitud.getTitulo());
        solicitudCambioOutputDTO.setDescripcion(solicitud.getDescripcion());
        solicitudCambioOutputDTO.setIdCategoria(solicitud.getIdCategoria());
        solicitudCambioOutputDTO.setFechaAcontecimiento(solicitud.getFechaAcontecimiento());
        solicitudCambioOutputDTO.setIdEtiquetas(solicitud.getIdEtiquetas());
        solicitudCambioOutputDTO.setArchivosMultimedia(solicitud.getMultimedia());


        LugarDTO lugar = new LugarDTO();
        lugar.setLatitud(solicitud.getLugar().get().getLatitud());
        lugar.setLongitud(solicitud.getLugar().get().getLongitud());
        lugar.setPais(solicitud.getLugar().get().getPais().getNombre());

        solicitudCambioOutputDTO.setLugar(Optional.of(lugar));
        return solicitudCambioOutputDTO;
    }
}
