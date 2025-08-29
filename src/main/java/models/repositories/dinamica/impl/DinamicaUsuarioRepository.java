//package models.repositories.dinamica.impl;
//
//import models.dtos.input.PageInputDTO;
//import models.entities.Dinamica.Usuario;
//import models.repositories.dinamica.IUsuarioRepository;
//import org.springframework.context.annotation.Profile;
//import org.springframework.stereotype.Repository;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.concurrent.atomic.AtomicLong;
//
//@Profile("Dinamica")
//@Repository
//public class DinamicaUsuarioRepository implements IUsuarioRepository {
//    private final Map<Long, Usuario> usuarios = new HashMap<>();
//    private final Map<String, Long> usuarioToId = new HashMap<>();
//    private final AtomicLong idGenerator = new AtomicLong(1);
//
//    @Override
//    public Usuario save(Usuario usuario) {
//        if(usuario.getId() == null) {
//            Long id = idGenerator.getAndIncrement();
//            usuario.setId(id);
//            this.usuarios.put(id, usuario);
//            this.usuarioToId.put(usuario.getNombre(), id);
//        } else {
//            this.usuarios.put(usuario.getId(), usuario);
//            this.usuarioToId.put(usuario.getNombre(), usuario.getId());
//        }
//        return usuario;
//    }
//
//    @Override
//    public Usuario getByName(String nombreUsuario) {
//        Long id = this.usuarioToId.get(nombreUsuario);
//        return this.usuarios.get(id);
//    }
//
//    @Override
//    public Usuario getById(Long id) {
//        return this.usuarios.get(id);
//    }
//
//
//    @Override
//    public List<Usuario> getAllByPage(PageInputDTO paginacion) {
//        List<Usuario> usuarios = new ArrayList<>(this.usuarios.values());
//
//        int starIndex = (paginacion.getPage() - 1) * paginacion.getLimit();
//        int endIndex = Math.min(starIndex + paginacion.getLimit(), usuarios.size());
//
//        return usuarios.subList(starIndex, endIndex);
//    }
//
//    @Override
//    public Integer countAll() {
//        return this.usuarios.size();
//    }
//}
