package models.dtos.output.agregacion;

import lombok.Data;
import models.entities.Agregacion.Coleccion;

import java.util.ArrayList;
import java.util.List;

@Data
public class ColeccionOutputDTO {
    private String idColeccion;
    private String titulo;
    private String descripcion;
    private List<String> fuentes = new ArrayList<>();
    private CriterioPertenenciaOutputDTO criterios;
    private String metodoConsenso;
    private List<HechoAgregacionOutputDTO> hechos;

    public static ColeccionOutputDTO toOutputDTO(Coleccion coleccion) {
        ColeccionOutputDTO coleccionOutputDTO = new ColeccionOutputDTO();

        coleccionOutputDTO.setIdColeccion(coleccion.getId());
        coleccionOutputDTO.setTitulo(coleccion.getTitulo());
        coleccionOutputDTO.setDescripcion(coleccion.getDescripcion());
        coleccion.getFuentes().forEach(fuente -> {
            coleccionOutputDTO.getFuentes().add(fuente.name());
        });

        coleccionOutputDTO.setCriterios(CriterioPertenenciaOutputDTO.toOutputDTO(coleccion));

        if(coleccion.getMetodoConsenso() != null) {
            coleccionOutputDTO.setMetodoConsenso(coleccion.getMetodoConsenso().getString());
        }

        coleccionOutputDTO.setHechos(new ArrayList<>());
        coleccion.getHechosDisponibles().forEach(hecho -> {
            var hechoOutputDTO = HechoAgregacionOutputDTO.toOutputDTO(hecho);
            coleccionOutputDTO.getHechos().add(hechoOutputDTO);
        });

        return coleccionOutputDTO;
    }
}
