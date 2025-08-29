package models.repositories.dinamica;

import models.dtos.input.PageInputDTO;
import models.entities.Dinamica.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IUsuarioRepository extends JpaRepository<Usuario, Long> {
    public Usuario findByEmail(String email);
    public List<Usuario> getAllByPage(PageInputDTO page);
}