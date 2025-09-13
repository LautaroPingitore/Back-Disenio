package agregacion.services.impl;

import agregacion.models.entities.Normalizacion.INormalizador;
import agregacion.models.entities.Normalizacion.StringHijo;
import agregacion.models.entities.Normalizacion.StringRaiz;
import agregacion.models.repositories.INormalizadorRepository;
import agregacion.services.INormalizadorService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
public class NormalizadorService implements INormalizadorService {
    private INormalizadorRepository normalizadorRepository;
    private INormalizador normalizador;

    // Cahce de Map<StringNormalizado, StringRaiz>
    private Map<String, String> cache;

    @PostConstruct
    public void iniciarCache() {
        this.cargarCacheCompleta();
    }

    public NormalizadorService(INormalizadorRepository normalizadorRepository,
                               INormalizador normalizador) {
        this.normalizadorRepository = normalizadorRepository;
        this.normalizador = normalizador;
    }

    @Override
    public String normalizar(String textoANormalizar) {
        String normal = this.normalizador.normalizar(textoANormalizar, this.cache);

        if(normal == null) {
            StringRaiz nuevo = new StringRaiz();
            nuevo.setRaiz(textoANormalizar);
            this.normalizadorRepository.save(nuevo);

            this.cache.put(this.normalizador.limpiar(textoANormalizar), textoANormalizar);
            return textoANormalizar;
        } else {
            String padre = this.cache.get(normal);
            if(padre.equals(this.normalizador.limpiar(normal))) return padre;

            StringRaiz raiz = this.normalizadorRepository.findByRaiz(padre);
            StringHijo hijo = new StringHijo();
            raiz.getHijos().add(hijo);
            this.normalizadorRepository.save(raiz);

            return padre;
        }
    }

    @Override
    public void mergearStrings(String principal, String secundario) {
        // 1. Buscar el secundario en la bd
        // 2. Si es hijo hace x
        // Si es raiz hace y
        return;
    }

    private void cargarCacheCompleta() {
        cache.clear();

        List<StringRaiz> todasRaices = this.normalizadorRepository.findAll();
        for (StringRaiz raiz : todasRaices) {
            agregarRaizAlCache(raiz);
        }
    }

    private void agregarRaizAlCache(StringRaiz raiz) {
        String raizNormalizada = this.normalizador.limpiar(raiz.getRaiz());

        cache.put(raizNormalizada, raiz.getRaiz());

        // Agregar todos los hijos
        for (StringHijo hijo : raiz.getHijos()) {
            String hijoNormalizado = this.normalizador.limpiar(hijo.getHijo());
            cache.put(hijoNormalizado, raiz.getRaiz());
        }
    }
}
