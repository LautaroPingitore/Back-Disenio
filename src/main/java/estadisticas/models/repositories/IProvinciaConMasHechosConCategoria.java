package estadisticas.models.repositories;

import estadisticas.models.entities.ProvinciaConMasHechosConCategoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

@Repository
public interface IProvinciaConMasHechosConCategoria extends JpaRepository<ProvinciaConMasHechosConCategoria, Long> {
    @Query("SELECT MAX(e.fechaCalculo) FROM ProvinciaConMasHechosConCategoria e")
    Date ultimaFecha();
    List<ProvinciaConMasHechosConCategoria> findAllByFechaCalculo(Date fechaCalculo);
}
