package models.repositories.dinamica;

import models.dtos.input.PageInputDTO;
import models.entities.Dinamica.Usuario;
import java.util.List;

public interface IUsuarioRepository {
    public Usuario save(Usuario usuario);
    public Usuario getByName(String nombreUsuario);
    public Usuario getById(Long id);
    public List<Usuario> getAllByPage(PageInputDTO page);

    public Integer countAll();
}