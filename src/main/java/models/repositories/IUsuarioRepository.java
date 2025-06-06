package models.repositories;

import models.entities.Dinamica.Usuario;
import java.util.List;

public interface IUsuarioRepository {
    public Usuario save(Usuario usuario);
    public Boolean deleteByUsuario(Usuario usuario);
    public List<Usuario> getAll();
    public Usuario getByName(String nombreUsuario);
    public Usuario getById(Long id);
}