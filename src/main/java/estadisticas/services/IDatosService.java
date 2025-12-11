package estadisticas.services;

import estadisticas.models.dto.output.CategoriaConMasHechosDTO;
import estadisticas.models.dto.output.ProvinciaConMasHechosConCategoriaDTO;
import estadisticas.models.dto.output.ProvinciaConMasHechosDeColeccionDTO;
import estadisticas.models.dto.output.SpamDTO;

import java.util.List;

public interface IDatosService {
    CategoriaConMasHechosDTO getCategoriaConMasHechos();
    List<ProvinciaConMasHechosConCategoriaDTO> getProvinciaMasHechosDeCategoria();
    List<ProvinciaConMasHechosDeColeccionDTO> getProvinciaMasHechosDeColeccion();
    SpamDTO getSpam();
}
