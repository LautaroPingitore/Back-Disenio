package estatica.models.dto;

import estatica.models.entities.CategoriaE;
import estatica.models.entities.CiudadE;
import estatica.models.entities.LocalidadE;
import estatica.models.entities.ProvinciaE;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;
import java.util.Set;

@Getter @Setter
@AllArgsConstructor
public class SetsImportDTO {
    private Set<String> nombresHechos;
    private Map<String, CategoriaE> categorias;
    private Map<String, LocalidadE> nombreLocalidades;
    private Map<String, CiudadE> nombreCiudades;
    private Map<String, ProvinciaE> nombreProvincias;
}
