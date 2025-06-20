package models.dtos.output.dinamica;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import models.dtos.MultimediaDTO;
import models.dtos.output.CiudadOutputDTO;
import models.entities.Commons.Etiqueta;
import models.entities.Dinamica.SolicitudCambio;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class SolicitudCambioOutputDTO {
    private Long id;
    private Long idHecho;
    private String titulo;
    private String descripcion;
    private String categoria;
    private CiudadOutputDTO ciudad;
    private Date fechaAcontecimiento;
    private List<String> etiquetas;
    private List<MultimediaDTO> multimedia;
    private Boolean resuelta;

    public static SolicitudCambioOutputDTO toOutputDTO(SolicitudCambio solicitud) {
        SolicitudCambioOutputDTO dto = new SolicitudCambioOutputDTO();
        dto.setId(solicitud.getId());
        dto.setIdHecho(solicitud.getIdHecho());
        dto.setTitulo(solicitud.getTitulo());
        dto.setDescripcion(solicitud.getDescripcion());
        if(solicitud.getCategoria() != null) {
            dto.setCategoria(solicitud.getCategoria().getNombre());
        }
        if(solicitud.getCiudad() != null) {
            dto.setCiudad(CiudadOutputDTO.toOutputDTO(solicitud.getCiudad()));
        }
        dto.setFechaAcontecimiento(solicitud.getFechaAcontecimiento());
        if(solicitud.getEtiquetas() != null && !solicitud.getEtiquetas().isEmpty()) {
            dto.setEtiquetas(solicitud.getEtiquetas().stream()
                    .map(Etiqueta::getNombre)
                    .collect(Collectors.toList()));
        }
        if(solicitud.getMultimedia() != null && !solicitud.getMultimedia().isEmpty()) {
            dto.setMultimedia(solicitud.getMultimedia().stream()
                    .map(MultimediaDTO::toOutputDTO)
                    .collect(Collectors.toList()));
        }

        dto.setResuelta(solicitud.getResuelta());
        return dto;
    }
}