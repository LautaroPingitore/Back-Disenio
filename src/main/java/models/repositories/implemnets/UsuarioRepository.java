package models.repositories.implemnets;

import models.entities.Usuario;
import models.repositories.IUsuarioRepository;
import java.util.List;
import java.util.ArrayList;

public class UsuarioRepository implements IUsuarioRepository {
    private List<Usuario> usuarios;
    private Long nextId;

    public UsuarioRepository() {
        this.usuarios = new ArrayList<>();
        this.nextId = 0L;
    }

    @Override
    public void guardarUsuario(Usuario usuario) {
        usuario.setId(this.nextId);
        this.usuarios.add(usuario);
        this.nextId++;
    }
    @Override
    public void eliminarUsuario(Usuario usuario) {
        this.usuarios.remove(usuario);
    }
    @Override
    public List<Usuario> obtenerUsuarios() {
        return this.usuarios;
    }
    @Override
    public Usuario obtenerUsuarioPorNombre(String nombreUsuario) {
        return this.usuarios.stream()
                .filter(usuario -> usuario.getNombre().equalsIgnoreCase(nombreUsuario))
                .findFirst()
                .orElse(null);
    }
    @Override
    public Usuario obtenerUsuarioPorId(Long id) {
        return this.usuarios.stream()
                .filter(usuario -> usuario.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
