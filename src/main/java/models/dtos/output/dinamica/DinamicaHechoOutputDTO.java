package models.dtos.output.dinamica;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import models.dtos.MultimediaDTO;
import models.dtos.output.CiudadOutputDTO;
import models.entities.Commons.Etiqueta;
import models.entities.Dinamica.HechoDinamica;
import models.entities.Dinamica.clasesComunes.EtiquetaD;

import java.util.Date;
import java.util.List;

@Data
public class DinamicaHechoOutputDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private CiudadOutputDTO ciudad;
    private Date fechaAcontecimiento;
    private Date fechaCarga;
    private List<String> etiquetas;
    private UsuarioOutputDTO usuario;
    private List<MultimediaDTO> multimedia;

    static public DinamicaHechoOutputDTO toOutputDTO(HechoDinamica hecho) {
        DinamicaHechoOutputDTO output = new DinamicaHechoOutputDTO();
        output.setId(hecho.getId());
        output.setTitulo(hecho.getTitulo());
        output.setDescripcion(hecho.getDescripcion());
        output.setCategoria(hecho.getCategoria().getNombre());
        var ciudadDto = new CiudadOutputDTO();
        ciudadDto.setId(hecho.getCiudad().getId());
        ciudadDto.setNombre(hecho.getCiudad().getNombre());
        output.setCiudad(ciudadDto);
        output.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
        output.setFechaCarga(hecho.getFechaCarga());
        output.setEtiquetas(hecho.getEtiquetas().stream().map(EtiquetaD::getNombre).toList());
        if(hecho.getUsuario() != null) {
            output.setUsuario(UsuarioOutputDTO.toOutputDTO(hecho.getUsuario()));
        } else {
            output.setUsuario(null);
        }

        output.setMultimedia(hecho.getMultimedia().stream().map(MultimediaDTO::toOutputDTO).toList());
        return output;
    }
}
