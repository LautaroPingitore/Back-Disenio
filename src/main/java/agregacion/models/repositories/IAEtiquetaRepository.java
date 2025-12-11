package agregacion.models.repositories;

import agregacion.models.entities.EtiquetaA;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IAEtiquetaRepository extends JpaRepository<EtiquetaA,Long> {
    EtiquetaA findByNombre(String nombre);
}
