package agregacion.services;

public interface ISpamService {
    Boolean esSpam(String texto);
    Boolean agregarComoSpam(String texto);
}
