package agregacion.services.impl;

import agregacion.models.repositories.INormalizadorRepository;
import agregacion.services.INormalizadorService;
import org.springframework.stereotype.Service;

@Service
public class NormalizadorService implements INormalizadorService {
    private INormalizadorRepository normalizadorRepository;

    public NormalizadorService(INormalizadorRepository normalizadorRepository) {
        this.normalizadorRepository = normalizadorRepository;
    }

    // TODO
    @Override
    public String normalizar(String texto) {
        return "";
    }

    @Override
    public Boolean agregarPadreSinHijos(String raiz) {
        return null;
    }

    @Override
    public Boolean agregarNormalizacion(String raiz, String hijo) {
        return null;
    }
}
