package _exceptions;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String entidad, String atributo, String valor) {
        super(entidad + " no encontrado(a) con " + atributo + ": " + valor);
    }
}
