package agregacion.models.dto.output;

import lombok.Data;
import agregacion.models.entities.Coleccion;

import java.sql.Date;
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
    private Date fechaCreacion;
    private PageOutputDTO hechos;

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

        coleccionOutputDTO.setFechaCreacion(coleccion.getFechaCarga());

        var listaHechos = new ArrayList<>(coleccion.getHechos());
        final int pageSize = 5;
        int totalPages = (listaHechos.size() + pageSize - 1) / pageSize;
        var paginaEntidades = listaHechos.subList(0, Math.min(listaHechos.size(), pageSize));

        List<HechoAgregacionOutputDTO> paginaDTOs = paginaEntidades.stream()
                .map(HechoAgregacionOutputDTO::toOutputDTO)
                .toList();

        coleccionOutputDTO.setHechos(new PageOutputDTO(
                totalPages,
                (long) listaHechos.size(),
                1,
                new ArrayList<>(paginaDTOs)
        ));

        return coleccionOutputDTO;
    }
}
