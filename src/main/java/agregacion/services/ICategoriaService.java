package agregacion.services;

import org.springframework.stereotype.Service;

public interface ICategoriaService {
    void mergeCategorias(String stringPadre, String stringARemplazar);
}