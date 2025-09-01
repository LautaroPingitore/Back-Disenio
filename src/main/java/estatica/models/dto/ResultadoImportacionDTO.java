package estatica.models.dto;

import estatica.models.entities.CategoriaE;
import estatica.models.entities.HechoEstatica;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
@AllArgsConstructor
public class ResultadoImportacionDTO {
    private List<HechoEstatica> hechosImport;
    private List<CategoriaE> categoriaImport;
}
