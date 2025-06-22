package models.dtos.output.agregacion;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import models.dtos.RangoFechasDTO;
import models.entities.Agregacion.Coleccion;
import models.entities.Agregacion.Criterios.CriterioDePertenencia;
import models.entities.Agregacion.Criterios.CriterioSegunCategoria;
import models.entities.Agregacion.Criterios.CriterioSegunFecha;
import models.entities.Agregacion.Criterios.CriterioSegunLugar;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

@Data
public class CriterioPertenenciaOutputDTO {
    private String categoria;
    private RangoFechasDTO fecha;
    private String pais;

    public static CriterioPertenenciaOutputDTO toOutputDTO(Coleccion coleccion) {
        CriterioPertenenciaOutputDTO dto = new CriterioPertenenciaOutputDTO();

        for(CriterioDePertenencia criterio : coleccion.getCriterios()) {
            if(criterio instanceof CriterioSegunCategoria) {
                dto.setCategoria(((CriterioSegunCategoria) criterio).getCategoria().getNombre());
            }
            if(criterio instanceof CriterioSegunFecha) {
                SimpleDateFormat formateador = new SimpleDateFormat("dd/MM/yyyy");
                RangoFechasDTO rango = new RangoFechasDTO();
                rango.setFechaInicio(formateador.format(((CriterioSegunFecha)criterio).getFechaInicio()));
                rango.setFechaFin(formateador.format(((CriterioSegunFecha)criterio).getFechaFin()));
                dto.setFecha(rango);
            }
            if(criterio instanceof CriterioSegunLugar) {
                dto.setPais(((CriterioSegunLugar)criterio).getPais().getNombre());
            }
        }

        return dto;
    }
}
