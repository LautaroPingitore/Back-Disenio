package models.repositories.dinamica;

import models.dtos.input.PageInputDTO;
import models.entities.Agregacion.FiltroHecho;
import models.entities.Dinamica.HechoDinamica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IDinamicaHechoRepository extends JpaRepository<HechoDinamica, Long> {
    public HechoDinamica findByTitulo(String titulo);
    public List<HechoDinamica> getAllByPage(PageInputDTO page);
    public List<HechoDinamica> getHechosEditables();
}
