package models.repositories.impl.dinamica;

import models.entities.Dinamica.Usuario;
import models.repositories.IUsuarioRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class DinamicaUsuarioRepository implements IUsuarioRepository {
    private final Map<Long, Usuario> usuarios = new HashMap<>();
    private final Map<String, Long> usuarioToId = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Usuario save(Usuario usuario) {
        if(usuario.getId() == null) {
            Long id = idGenerator.getAndIncrement();
            usuario.setId(id);
            this.usuarios.put(id, usuario);
            this.usuarioToId.put(usuario.getNombre(), id);
        } else {
            this.usuarios.put(usuario.getId(), usuario);
            this.usuarioToId.put(usuario.getNombre(), usuario.getId());
        }
        return usuario;
    }
    @Override
    public Boolean deleteByUsuario(Usuario usuario) {
        if(usuario.getId() == null) return false;
        if(this.usuarios.get(usuario.getId()) == null) return false;

        this.usuarios.remove(usuario.getId());
        this.usuarioToId.remove(usuario.getNombre());
        return true;
    }

    @Override
    public List<Usuario> getAll() {
        return new ArrayList<>(this.usuarios.values());
    }

    @Override
    public Usuario getByName(String nombreUsuario) {
        Long id = this.usuarioToId.get(nombreUsuario);
        return this.usuarios.get(id);
    }

    @Override
    public Usuario getById(Long id) {
        return this.usuarios.get(id);
    }
}
