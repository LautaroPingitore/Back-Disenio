package models.repositories.dinamica;

import models.dtos.input.PageInputDTO;
import models.entities.Agregacion.FiltroHecho;
import models.entities.Dinamica.HechoDinamica;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IDinamicaHechoRepository {
// public interface IDinamicaHechoRepository extends JpaRepository<HechoDinamica, Long> {
    public HechoDinamica save(HechoDinamica hechoDinamica);
    public HechoDinamica getById(Long idHecho);
    public HechoDinamica getByTitulo(String titulo);
    public List<HechoDinamica> getAll();
    public List<HechoDinamica> getAllByPage(PageInputDTO page);
    public List<HechoDinamica> getHechosEditables();

    public Integer countAll();
}
