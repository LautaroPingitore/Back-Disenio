package agregacion.models.repositories;

import Z_deprecados.dto.input.PageInputDTO;
import agregacion.models.entities.FiltroHecho;
import agregacion.models.entities.HechoAgregacion;
import agregacion.models.entities.CargaOrigen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IAgregacionHechoRepository extends JpaRepository<HechoAgregacion, Long> {
    public List <HechoAgregacion> getHechosSinColeccion();
}

