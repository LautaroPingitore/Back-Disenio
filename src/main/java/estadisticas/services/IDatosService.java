package estadisticas.services;

import estadisticas.models.dto.output.*;
import estadisticas.models.entities.DiaHechosSegunCategoria;

import java.util.List;

public interface IDatosService {
    CategoriaConMasHechosDTO getCategoriaConMasHechos();
    List<ProvinciaConMasHechosConCategoriaDTO> getProvinciaMasHechosDeCategoria();
    List<ProvinciaConMasHechosDeColeccionDTO> getProvinciaMasHechosDeColeccion();
    List<DiaHechosSegunCategoriaDTO> getDiaHechosSegunCategoria();
    SpamDTO getSpam();
}
