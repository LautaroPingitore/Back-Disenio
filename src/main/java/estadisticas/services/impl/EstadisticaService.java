package estadisticas.services.impl;

import estadisticas.models.repositories.*;
import org.springframework.stereotype.Service;

@Service
public class EstadisticaService {
    private ICantSpamRepository cantSpamRepository;
    private ICategoriaConMasHechosRepository categoriaConMasHechosRepository;
    private IHoraHechosSegunCategoriaRepository horaHechosSegunCategoriaRepository;
    private IProvinciaConMasHechosEnColeccion provinciaConMasHechosEnColeccion;
    private IProvinciaConMasHechosConCategoria provinciaConMasHechosConCategoria;

    public EstadisticaService(ICantSpamRepository cantSpamRepository,
                              ICategoriaConMasHechosRepository categoriaConMasHechosRepository,
                              IHoraHechosSegunCategoriaRepository horaHechosSegunCategoriaRepository,
                              IProvinciaConMasHechosEnColeccion provinciaConMasHechosEnColeccion,
                              IProvinciaConMasHechosConCategoria provinciaConMasHechosConCategoria
    ) {
        this.cantSpamRepository = cantSpamRepository;
        this.categoriaConMasHechosRepository = categoriaConMasHechosRepository;
        this.horaHechosSegunCategoriaRepository = horaHechosSegunCategoriaRepository;
        this.provinciaConMasHechosEnColeccion = provinciaConMasHechosEnColeccion;
        this.provinciaConMasHechosConCategoria = provinciaConMasHechosConCategoria;
    }
}
