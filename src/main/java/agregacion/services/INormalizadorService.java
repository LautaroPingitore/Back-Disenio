package agregacion.services;

public interface INormalizadorService {
    String normalizar(String texto);
    Boolean agregarPadreSinHijos(String raiz);
    Boolean agregarNormalizacion(String raiz, String hijo);
}
