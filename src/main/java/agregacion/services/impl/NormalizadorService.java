package agregacion.services.impl;

import agregacion.models.entities.HechoAgregacion;
import agregacion.models.entities.Normalizacion.INormalizador;
import agregacion.models.entities.Normalizacion.StringHijo;
import agregacion.models.entities.Normalizacion.StringRaiz;
import agregacion.models.repositories.IAgregacionHechoRepository;
import agregacion.models.repositories.INormalizadorRepository;
import agregacion.services.INormalizadorService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class NormalizadorService implements INormalizadorService {
    private INormalizadorRepository normalizadorRepository;
    private INormalizador normalizador;
    private IAgregacionHechoRepository hechoRepository;

    // Cahce de Map<StringNormalizado, StringRaiz>
    private Map<String, String> cache = new ConcurrentHashMap<>();

    public NormalizadorService(INormalizadorRepository normalizadorRepository, INormalizador normalizador, IAgregacionHechoRepository hechoRepository) {
        this.normalizadorRepository = normalizadorRepository;
        this.normalizador = normalizador;
        this.hechoRepository = hechoRepository;
        this.cargarCacheCompleta();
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

            if (padre == null) {
                // La carrera ocurrió. El caché cambió.
                // Actuamos como si la clave nunca hubiera existido.
                return this.normalizar(textoANormalizar); // Re-intentamos (o creamos una nueva raíz)
            }

            if (padre.equalsIgnoreCase(textoANormalizar)) {
                return padre;
            }

            StringRaiz raiz = this.normalizadorRepository.findByRaiz(padre);

            boolean yaEsHijo = raiz.getHijos().stream()
                    .anyMatch(h -> h.getHijo().equalsIgnoreCase(textoANormalizar));

            if (yaEsHijo) {
                return padre;
            }

            StringHijo hijo = new StringHijo();
            hijo.setHijo(textoANormalizar);
            hijo.setPadre(raiz);

            raiz.getHijos().add(hijo);
            this.normalizadorRepository.save(raiz);

            return padre; // Devuelve la raíz normalizada
        }
    }

    // RaizA -> A1, A2, A3
    // RaizB -> B1, B2, A4

    // CASO 1: Mergear RaizA con A4
    // - Eliminas A4 de RaizB
    // - Agregas A4 a RaizA

    // CASO 2: Mergear RaizA con RaizB
    // - Agregas todos los hijos de RaizB a RaizA
    // - Eliminás RaizB
    // - Agregas RaizB como hijo de RaizA

    @Override
    public void mergearStrings(String principal, String secundario) {
        StringRaiz raiz = this.normalizadorRepository.findByRaiz(principal);
        List<StringHijo> hijos = raiz.getHijos();

        StringRaiz raizSecundaria = this.normalizadorRepository.findByRaiz(secundario);
        if(raizSecundaria == null) {
            // Significa que es hija de otro
            String nombreRaizSecundaria = this.cache.get(this.normalizador.limpiar(secundario));
            raizSecundaria = this.normalizadorRepository.findByRaiz(nombreRaizSecundaria);
            StringHijo nuevoHijo = raizSecundaria.getHijos()
                    .stream()
                    .filter(h -> h.getHijo().equals(secundario))
                    .findFirst().orElse(null);

            raizSecundaria.getHijos().remove(nuevoHijo);
            this.normalizadorRepository.save(raizSecundaria);
            hijos.add(nuevoHijo);
        } else {
            // Significa que es raiz
            raizSecundaria.getHijos().forEach(r -> {
                r.setPadre(raiz);
                hijos.add(r);
                this.cache.put(this.normalizador.limpiar(r.getHijo()), principal);
            });

            //convierte la raiz secundaria en hijo
            StringHijo nuevoHijo = new StringHijo();
            nuevoHijo.setPadre(raiz);
            nuevoHijo.setHijo(raizSecundaria.getRaiz());
            hijos.add(nuevoHijo);

            this.normalizadorRepository.deleteById(raizSecundaria.getId()); //elimina raiz secundaria con hijos
        }

        this.cache.put(this.normalizador.limpiar(secundario), principal);
        raiz.setHijos(hijos);
        this.normalizadorRepository.save(raiz);

        this.actualizarCategoriaHechos(principal, secundario);
    }

    private void cargarCacheCompleta() {
        this.cache.clear();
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

    private void actualizarCategoriaHechos(String anterior, String nueva) {
        List<HechoAgregacion> hechos = this.hechoRepository.findAllByCategoria(anterior);
        hechos.forEach(h -> {
            h.setCategoria(nueva);
            this.hechoRepository.save(h);
        });
    }
}
