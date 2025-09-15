package agregacion.services;

public interface INormalizadorService {
    String normalizar(String texto);
    void mergearStrings(String principal, String secundario);
}
