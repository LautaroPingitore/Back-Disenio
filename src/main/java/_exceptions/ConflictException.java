package _exceptions;

public class ConflictException extends RuntimeException {
    public ConflictException(String entidad, String atributo, String valor) {
        super("Ya existe un(a) " + entidad + " con " + atributo + ": " + valor);
    }
}
