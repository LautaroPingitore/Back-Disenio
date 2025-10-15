package estadisticas.models.repositories;

import estadisticas.models.entities.ProvinciaConMasHechosEnColeccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

@Repository
public interface IProvinciaConMasHechosEnColeccion extends JpaRepository<ProvinciaConMasHechosEnColeccion, Long> {
    @Query("SELECT MAX(e.fechaCalculo) FROM ProvinciaConMasHechosEnColeccion e")
    Date ultimaFecha();
    List<ProvinciaConMasHechosEnColeccion> findByFechaCalculo(Date fecha);
}
