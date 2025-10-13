package dinamica.models.repositories;

import dinamica.models.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IUsuarioRepository extends JpaRepository<Usuario, Long> {
    public Usuario findByEmail(String email);

    Usuario findByNombreUsuario(String nombreUsuario);
}