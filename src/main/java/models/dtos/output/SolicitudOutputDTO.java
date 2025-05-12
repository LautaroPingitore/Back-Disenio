package models.dtos.output;

import models.entities.EstadoSolicitud;

import lombok.Data;



@Data
public class SolicitudOutputDTO {
    private Long id;
    private String justificacion;
    private HechoOutputDTO hecho;
    private EstadoSolicitud estado;
   // private String fechaCreacion;
    //private String fechaResolucion;


    // Getters and Setters
}
