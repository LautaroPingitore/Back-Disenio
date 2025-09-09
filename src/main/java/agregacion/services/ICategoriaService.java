package agregacion.services;

public interface ICategoriaService {
    void mergeCategorias(Long categoriaRaizId, Long categoriaHijaId);
}