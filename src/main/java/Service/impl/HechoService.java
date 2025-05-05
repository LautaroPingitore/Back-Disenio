package Service.impl;

import Service.IHechoService;
import models.repositories.ICategoriaRepository;
import models.repositories.IEtiquetaRepository;
import models.repositories.IHechosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HechoService implements IHechoService {
    @Autowired
    private IHechosRepository hechosRepository;

    @Autowired
    private ICategoriaRepository categoriaRepository;

    @Autowired
    private IEtiquetaRepository etiquetaRepository;

    //@Override
//    public void crear() {
    //}
}