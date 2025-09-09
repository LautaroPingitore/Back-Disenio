package agregacion.services.impl;

import agregacion.models.entities.Normalizacion.StringHijo;
import agregacion.models.entities.Normalizacion.StringRaiz;
import agregacion.models.repositories.IAgregacionHechoRepository;
import agregacion.models.repositories.INormalizadorRepository;
import agregacion.services.ICategoriaService;
import org.springframework.stereotype.Service;

@Service
public class CategoriaService implements ICategoriaService {

    private IAgregacionHechoRepository agregacionHechoRepository;
    private ICategoriaService categoriaService;
    private INormalizadorRepository normalizadorRepository;

    @Override
    public void mergeCategorias(Long idCategoriaRaizPrincipal, Long idCategoriaRaizSecundaria) {

        StringRaiz categoriaRaizPrincipal = this.normalizadorRepository.findById(idCategoriaRaizPrincipal).orElse(null);
        StringRaiz categoriaRaizSecundaria = this.normalizadorRepository.findById(idCategoriaRaizSecundaria).orElse(null);

        if(categoriaRaizPrincipal == null || categoriaRaizSecundaria == null) {
            throw new RuntimeException("Categoria no existente");
        }

        // todo Actualizo los hechos que referencian a la secundaria para que referencien a la principal

        // Muevo los hijos de la secundaria a la principal (copilot a full)
        if (categoriaRaizSecundaria.getHijos() != null) {
            for (StringHijo hijo : categoriaRaizSecundaria.getHijos()) {
                hijo.setPadre(categoriaRaizPrincipal);
            }
            if (categoriaRaizPrincipal.getHijos() != null) {
                categoriaRaizPrincipal.getHijos().addAll(categoriaRaizSecundaria.getHijos());
            } else {
                categoriaRaizPrincipal.setHijos(categoriaRaizSecundaria.getHijos());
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