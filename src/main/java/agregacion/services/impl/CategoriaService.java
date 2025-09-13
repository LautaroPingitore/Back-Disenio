package agregacion.services.impl;

import agregacion.models.entities.CategoriaA;
import agregacion.models.entities.HechoAgregacion;
import agregacion.models.repositories.IACategoriaRepository;
import agregacion.models.repositories.IAgregacionHechoRepository;
import agregacion.models.repositories.INormalizadorRepository;
import agregacion.services.ICategoriaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService implements ICategoriaService {

    private final IAgregacionHechoRepository hechoRepository;
    private final IACategoriaRepository categoriaARepository;

    public CategoriaService(IAgregacionHechoRepository hechoRepository,
                            IACategoriaRepository categoriaARepository) {
        this.hechoRepository = hechoRepository;
        this.categoriaARepository = categoriaARepository;
    }

    public void mergeCategorias(String categoriaRaiz, String categoriaARemplazar) {

        //Actualizo los hechos que referencian a la secundaria para que referencien a la principal
        CategoriaA categoriaPrincipal = this.categoriaARepository.findByNombre(categoriaRaiz);
        CategoriaA categoriaSecundaria = this.categoriaARepository.findByNombre(categoriaARemplazar);

        if(categoriaPrincipal == null || categoriaSecundaria == null) {
            throw new RuntimeException("Categoria no existente");
        }

        List<HechoAgregacion> hechos = this.hechoRepository.findByCategoria(categoriaSecundaria);
        for(HechoAgregacion hecho : hechos) {
            hecho.setCategoria(categoriaPrincipal);
        }

        hechoRepository.saveAll(hechos);
        categoriaARepository.delete(categoriaSecundaria);
    }

}