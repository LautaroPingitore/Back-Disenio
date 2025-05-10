package services.impl;

import models.dtos.LugarDTO;
import models.dtos.input.ColeccionInputDTO;
import models.dtos.output.ColeccionOutputDTO;
import models.dtos.output.HechoOutputDTO;
import models.entities.Categoria;
import models.entities.Coleccion;
import models.entities.Criterios.CriterioDePertenencia;
import models.entities.Etiqueta;
import models.entities.Hecho;
import models.repositories.ICategoriaRepository;
import models.repositories.IEtiquetaRepository;
import models.repositories.IHechosRepository;
import models.repositories.IPaisRepository;
import models.repositories.implemnets.ColeccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import services.IColeccionService;
import services.IHechoService;

import java.util.ArrayList;
import java.util.List;

public class ColeccionService implements IColeccionService {

    private ColeccionRepository coleccionRepository;
    private IHechosRepository hechosRepository;
    private ICategoriaRepository categoriaRepository;
    private IEtiquetaRepository etiquetaRepository;
    private IPaisRepository paisRepository;
    private IHechoService hechoService;


    public ColeccionService(ColeccionRepository coleccionRepository, IHechosRepository hechosRepository,
            ICategoriaRepository categoriaRepository, IEtiquetaRepository etiquetaRepository,
            IPaisRepository paisRepository, IHechoService hechoService) {
        this.coleccionRepository = coleccionRepository;
        this.hechosRepository = hechosRepository;
        this.categoriaRepository = categoriaRepository;
        this.etiquetaRepository = etiquetaRepository;
        this.paisRepository = paisRepository;
        this.hechoService = hechoService;
    }

    @Override
    public void eliminarColeccion(Long id) {
        //TODO
    }

    @Override
    public ColeccionOutputDTO crear(ColeccionInputDTO coleccionInputDTO) {
        Coleccion coleccion = new Coleccion();

        coleccionInputDTO.getIdHechos().forEach(id -> {
            var hecho = this.hechosRepository.obtenerHechoPorId(id);
            if (hecho != null) {
                coleccion.agregarHecho(hecho);
            }
        });

        coleccion.setTitulo(coleccionInputDTO.getTitulo());
        coleccion.setDescripcion(coleccionInputDTO.getDescripcion());

        coleccion.setCriterios(null);

        this.coleccionRepository.guardarColeccion(coleccion);

        return toOutputDTOColeccion(coleccion);

    }

    private ColeccionOutputDTO toOutputDTOColeccion(Coleccion coleccion) {
        ColeccionOutputDTO coleccionOutputDTO = new ColeccionOutputDTO();


        coleccionOutputDTO.setIdColeccion(coleccion.getId());
        coleccionOutputDTO.setTitulo(coleccion.getTitulo());
        coleccionOutputDTO.setDescripcion(coleccion.getDescripcion());

        coleccionOutputDTO.setHechos(new ArrayList<>());
        coleccion.getHechos().forEach(hecho -> {
            HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
            hechoOutputDTO = this.toOutputDTOHecho(hecho);
            coleccionOutputDTO.getHechos().add(hechoOutputDTO);
        });

        return coleccionOutputDTO;

    }


    @Override
    public ColeccionOutputDTO updateColeccion(ColeccionInputDTO coleccion) {
        var coleccionExistente = this.coleccionRepository.obtenerColeccionPorId(coleccion.getIdColeccion());

        if(coleccionExistente != null){
            return null;
        }

        coleccionExistente.setTitulo(coleccion.getTitulo());
        coleccionExistente.setDescripcion(coleccion.getDescripcion());
        //coleccionExistente.setIdHechos(new ArrayList<>());
        coleccionExistente.getHechos().forEach(hechoExistente -> {
            var hecho = this.hechosRepository.obtenerHechoPorId(hechoExistente.getId());
            if (hecho != null) {
                coleccionExistente.agregarHecho(hecho);
            }
        });


        return this.toOutputDTOColeccion(coleccionExistente);

    }

    private HechoOutputDTO toOutputDTOHecho(Hecho hecho) {
        HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
        hechoOutputDTO.setId(hecho.getId());
        hechoOutputDTO.setTitulo(hecho.getTitulo());
        hechoOutputDTO.setDescripcion(hecho.getDescripcion());
        hechoOutputDTO.setIdCategoria(hecho.getCategoria().getId());
        hechoOutputDTO.setFechaAcontecimiento(hecho.getFechaAcontecimiento().toString());
        hechoOutputDTO.setCargaOrigen(hecho.getCargaOrigen().toString());
        hechoOutputDTO.setIdEtiquetas(hecho.getEtiquetas()
                .stream()
                .map(Etiqueta::getId)
                .toList());
        hechoOutputDTO.setArchivosMultimedia(hecho.getMultimedia());


        LugarDTO lugar = new LugarDTO();
        lugar.setLatitud(hecho.getLugar().getLatitud());
        lugar.setLongitud(hecho.getLugar().getLongitud());
        lugar.setIdPais(hecho.getLugar().getPais().getId());

        hechoOutputDTO.setLugar(lugar);
        return hechoOutputDTO;
    }


}
