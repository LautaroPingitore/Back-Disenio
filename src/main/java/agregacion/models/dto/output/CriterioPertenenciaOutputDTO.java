package agregacion.models.dto.output;

import agregacion.models.dto.RangoFechaDTO;
import lombok.Data;
import agregacion.models.entities.Coleccion;
import agregacion.models.entities.Criterios.CriterioDePertenencia;
import agregacion.models.entities.Criterios.CriterioSegunCategoria;
import agregacion.models.entities.Criterios.CriterioSegunFecha;
import agregacion.models.entities.Criterios.CriterioSegunLugar;

import java.text.SimpleDateFormat;

@Data
public class CriterioPertenenciaOutputDTO {
    private String categoria;
    private RangoFechaDTO fecha;
    private String localidad;
    private String ciudad;
    private String provincia;

    public static CriterioPertenenciaOutputDTO toOutputDTO(Coleccion coleccion) {
        CriterioPertenenciaOutputDTO dto = new CriterioPertenenciaOutputDTO();

        for(CriterioDePertenencia criterio : coleccion.getCriterios()) {
            if(criterio instanceof CriterioSegunCategoria) {
                dto.setCategoria(((CriterioSegunCategoria) criterio).getCategoria());
            }
            if(criterio instanceof CriterioSegunFecha) {
                SimpleDateFormat formateador = new SimpleDateFormat("dd/MM/yyyy");
                RangoFechaDTO rango = new RangoFechaDTO();
                rango.setFechaInicio(formateador.format(((CriterioSegunFecha)criterio).getFechaInicio()));
                rango.setFechaFin(formateador.format(((CriterioSegunFecha)criterio).getFechaFin()));
                dto.setFecha(rango);
            }
            if(criterio instanceof CriterioSegunLugar) {
                dto.setLocalidad(((CriterioSegunLugar)criterio).getLocalidad());
                dto.setCiudad(((CriterioSegunLugar)criterio).getCiudad());
                dto.setProvincia(((CriterioSegunLugar)criterio).getProvincia());
            }
        }

        return dto;
    }
}
