package models.repositories;

import models.entities.Usuario;
import java.util.List;

public interface IUsuarioRepository {
    public void guardarUsuario(Usuario usuario);
    public void eliminarUsuario(Usuario usuario);
    public List<Usuario> obtenerUsuarios();
    public Usuario obtenerUsuarioPorNombre(String nombreUsuario);
    public Usuario obtenerUsuarioPorId(Long id);
}