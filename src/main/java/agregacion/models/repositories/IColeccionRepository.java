package agregacion.models.repositories;

import Z_deprecados.dto.input.PageInputDTO;
import agregacion.models.entities.Coleccion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IColeccionRepository extends JpaRepository<Coleccion, Long> {
    public Coleccion findByTitulo(String titulo);
}
