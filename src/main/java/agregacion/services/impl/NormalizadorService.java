package agregacion.services.impl;

import agregacion.models.entities.HechoAgregacion;
import agregacion.models.entities.Normalizacion.INormalizador;
import agregacion.models.entities.Normalizacion.StringHijo;
import agregacion.models.entities.Normalizacion.StringRaiz;
import agregacion.models.repositories.IAgregacionHechoRepository;
import agregacion.models.repositories.IStringRaizRepository;
import agregacion.models.repositories.IStringHijoRepository;
import agregacion.services.INormalizadorService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // <-- IMPORTANTE

import java.util.List;

@Service
public class NormalizadorService implements INormalizadorService {

    private final IStringRaizRepository stringRaizRepository;
    private final IStringHijoRepository hijoRepository;
    private final IAgregacionHechoRepository hechoRepository;
    private final INormalizador normalizador; // (Lo usamos para 'limpiar')

    public NormalizadorService(IStringRaizRepository stringRaizRepository,
                               IStringHijoRepository hijoRepository,
                               IAgregacionHechoRepository hechoRepository,
                               INormalizador normalizador) {
        this.stringRaizRepository = stringRaizRepository;
        this.hijoRepository = hijoRepository;
        this.hechoRepository = hechoRepository;
        this.normalizador = normalizador;
    }

    /**
     * Normaliza un texto consultando directamente la base de datos.
     * Es rápido porque las columnas 'limpias' están indexadas.
     */
    @Override
    @Transactional("agregacionTransactionManager")
    public String normalizar(String textoANormalizar) {
        String textoLimpio = this.normalizador.limpiar(textoANormalizar);

        // 1. Buscar si es una raíz
        StringRaiz raiz = this.stringRaizRepository.findByRaizLimpia(textoLimpio);
        if (raiz != null) {
            return raiz.getRaiz(); // Devuelve el string raíz (ej: "Incendio")
        }

        // 2. Buscar si es un hijo
        StringHijo hijo = this.hijoRepository.findByHijoLimpio(textoLimpio);
        if (hijo != null) {
            return hijo.getPadre().getRaiz(); // Devuelve la raíz de su padre
        }

        // 3. Es nuevo, crear una nueva raíz
        StringRaiz nuevo = new StringRaiz();
        nuevo.setRaiz(textoANormalizar, this.normalizador); // Usa el setter modificado
        this.stringRaizRepository.save(nuevo);

        return nuevo.getRaiz();
    }

    @Override
    @Transactional("agregacionTransactionManager")
    public void mergearStrings(String principal, String secundario) {
        // Obtenemos la raíz principal (ej: "Incendio")
        StringRaiz raizPrincipal = this.stringRaizRepository.findByRaiz(principal);
        if (raizPrincipal == null) {
            throw new RuntimeException("La raíz principal '" + principal + "' no existe.");
        }

        // Buscamos el string secundario. Puede ser una raíz o un hijo.
        StringRaiz raizSecundaria = this.stringRaizRepository.findByRaiz(secundario);

        if (raizSecundaria != null) {
            // CASO 2: Mergear Raíz con Raíz (ej: "Incendio" con "Fuego")

            // Re-asignamos todos los hijos de la raíz secundaria
            for (StringHijo hijo : raizSecundaria.getHijos()) {
                hijo.setPadre(raizPrincipal);
                raizPrincipal.getHijos().add(hijo);
            }
            raizSecundaria.getHijos().clear(); // Vaciamos la lista

            // Creamos un nuevo hijo para la raíz vieja
            StringHijo nuevoHijo = new StringHijo();
            nuevoHijo.setHijo(raizSecundaria.getRaiz(), this.normalizador); // ej: "Fuego"
            nuevoHijo.setPadre(raizPrincipal);
            raizPrincipal.getHijos().add(nuevoHijo);

            // Eliminamos la raíz secundaria
            this.stringRaizRepository.delete(raizSecundaria);

        } else {
            // CASO 1: Mergear Raíz con Hijo (ej: "Incendio" con "Llamas")
            StringHijo hijo = this.hijoRepository.findByHijo(secundario);
            if (hijo == null) {
                throw new RuntimeException("El string secundario '" + secundario + "' no existe.");
            }

            // Simplemente movemos el hijo al nuevo padre
            hijo.setPadre(raizPrincipal);
            this.hijoRepository.save(hijo); // Guardamos el cambio de padre
        }

        // Guardamos la raíz principal con sus nuevos hijos
        this.stringRaizRepository.save(raizPrincipal);

        // Finalmente, actualizamos los hechos
        this.actualizarCategoriaHechos(secundario, principal);
    }

    @Transactional("agregacionTransactionManager")
    protected void actualizarCategoriaHechos(String anterior, String nueva) {
        List<HechoAgregacion> hechos = this.hechoRepository.findAllByCategoria(anterior);
        hechos.forEach(h -> {
            h.setCategoria(nueva);
            this.hechoRepository.save(h);
        });
    }
}