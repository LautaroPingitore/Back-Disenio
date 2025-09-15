package agregacion.models.repositories;

import Z_deprecados.dto.input.PageInputDTO;
import agregacion.models.dto.output.ColeccionOutputDTO;
import agregacion.models.entities.SolicitudEliminacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISolicitudEliminacioRepository extends JpaRepository<SolicitudEliminacion, Long> {
    public List<SolicitudEliminacion> findAllByIdHecho( Long idHecho);
}
