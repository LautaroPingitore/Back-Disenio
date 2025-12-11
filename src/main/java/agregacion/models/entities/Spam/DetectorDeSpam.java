package agregacion.models.entities.Spam;

public interface DetectorDeSpam {
    public Boolean esSpam(String texto);
    void agregarSpam(String texto);
    void agregarNoSpam(String texto);
}
