package agregacion.services.impl;

import agregacion.models.entities.CategoriaA;
import agregacion.models.entities.Normalizacion.StringHijo;
import agregacion.models.entities.Normalizacion.StringRaiz;
import agregacion.models.entities.HechoAgregacion;
import agregacion.models.repositories.IACategoriaRepository;
import agregacion.models.repositories.IAgregacionHechoRepository;
import agregacion.models.repositories.INormalizadorRepository;
import agregacion.services.ICategoriaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService implements ICategoriaService {

    private final INormalizadorRepository normalizadorRepository;
    private final IAgregacionHechoRepository hechoRepository;
    private final IACategoriaRepository categoriaARepository;

    public CategoriaService(INormalizadorRepository normalizadorRepository,
                            IAgregacionHechoRepository hechoRepository,
                            IACategoriaRepository categoriaARepository) {
        this.normalizadorRepository = normalizadorRepository;
        this.hechoRepository = hechoRepository;
        this.categoriaARepository = categoriaARepository;
    }
    public void mergeCategorias(Long idCategoriaRaizPrincipal, Long idCategoriaRaizSecundaria) {

        StringRaiz categoriaRaizPrincipal = this.normalizadorRepository.findById(idCategoriaRaizPrincipal).orElse(null);
        StringRaiz categoriaRaizSecundaria = this.normalizadorRepository.findById(idCategoriaRaizSecundaria).orElse(null);

        if(categoriaRaizPrincipal == null || categoriaRaizSecundaria == null) {
            throw new RuntimeException("Categoria no existente");
        }

        //Actualizo los hechos que referencian a la secundaria para que referencien a la principal
        CategoriaA categoriaPrincipal = this.categoriaARepository.findByNombre(categoriaRaizPrincipal.getRaiz());
        CategoriaA categoriaSecundaria = this.categoriaARepository.findByNombre(categoriaRaizSecundaria.getRaiz());

        if(categoriaPrincipal == null || categoriaSecundaria == null) {
            throw new RuntimeException("Categoria no existente");
        }

        List<HechoAgregacion> hechos = this.hechoRepository.findByCategoria(categoriaSecundaria);
        for(HechoAgregacion hecho : hechos) {
            hecho.setCategoria(categoriaPrincipal);
        }

        hechoRepository.saveAll(hechos);

        // Muevo los hijos de la secundaria a la principal (copilot a full)
        if (categoriaRaizSecundaria.getHijos() != null && !categoriaRaizSecundaria.getHijos().isEmpty()) {
            if (categoriaRaizPrincipal.getHijos() == null) {
                categoriaRaizPrincipal.setHijos(new java.util.ArrayList<>());
            }
            for (StringHijo hijo : categoriaRaizSecundaria.getHijos()) {
                hijo.setPadre(categoriaRaizPrincipal);
                categoriaRaizPrincipal.getHijos().add(hijo);
            }
            categoriaRaizSecundaria.getHijos().clear();
        }

        // Agrego a la secundaria como hija de la principal (copilot a full)
        StringHijo nuevaHija = new StringHijo();
        nuevaHija.setPadre(categoriaRaizPrincipal);
        if (categoriaRaizPrincipal.getHijos() != null) {
            categoriaRaizPrincipal.getHijos().add(nuevaHija);
        } else {
            categoriaRaizPrincipal.setHijos(new java.util.ArrayList<>());
            categoriaRaizPrincipal.getHijos().add(nuevaHija);
        }

        // Elimino la secundaria
        this.normalizadorRepository.delete(categoriaRaizSecundaria);

        // Guardar cambios
        this.normalizadorRepository.save(categoriaRaizPrincipal);
        this.normalizadorRepository.save(categoriaRaizSecundaria);
    }

}