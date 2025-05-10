package services.impl;

import models.dtos.LugarDTO;
import models.dtos.input.ColeccionInputDTO;
import models.dtos.input.CriterioPertenenciaInputDTO;
import models.dtos.input.PageInputDTO;
import models.dtos.output.ColeccionOutputDTO;
import models.dtos.output.HechoOutputDTO;
import models.dtos.output.PageOutputDTO;
import models.entities.Coleccion;
import models.entities.Criterios.CriterioDePertenencia;
import models.entities.Criterios.CriterioSegunCategoria;
import models.entities.Criterios.CriterioSegunFecha;
import models.entities.Criterios.CriterioSegunLugar;
import models.entities.Etiqueta;
import models.entities.Hecho;
import models.entities.Usuario;
import models.entities.Utils.ParseFecha;
import models.repositories.*;
import models.repositories.implemnets.ColeccionRepository;
import org.springframework.stereotype.Service;
import services.IColeccionService;
import services.IHechoService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ColeccionService implements IColeccionService {

    private IColeccionRepository coleccionRepository;
    private IHechosRepository hechosRepository;
    private ICategoriaRepository categoriaRepository;
    private IPaisRepository paisRepository;


    public ColeccionService(ColeccionRepository coleccionRepository, IHechosRepository hechosRepository,
            ICategoriaRepository categoriaRepository,
            IPaisRepository paisRepository) {
        this.coleccionRepository = coleccionRepository;
        this.hechosRepository = hechosRepository;
        this.categoriaRepository = categoriaRepository;
        this.paisRepository = paisRepository;
    }

    @Override
    public void eliminarColeccion(Long id) {
        //TODO
    }

    @Override
    public PageOutputDTO getAllColecciones(PageInputDTO paginacion) {
        List<ColeccionOutputDTO> colecciones = this.coleccionRepository.
                obtenerColecciones()
                .stream()
                .map(this::toOutputDTOColeccion)
                .toList();

        return new PageOutputDTO(
                paginacion.getPage(),
                paginacion.getLimit(),
                this.coleccionRepository.countAll(),
                new ArrayList<>(colecciones)
        );
    }

    @Override
    public ColeccionOutputDTO crear(ColeccionInputDTO coleccionInputDTO) {
        Coleccion coleccion = new Coleccion.Builder(
                coleccionInputDTO.getTitulo(),
                coleccionInputDTO.getDescripcion()
        ).build();

        coleccionInputDTO.getIdHechos().forEach(id -> {
            var hecho = this.hechosRepository.obtenerHechoPorId(id);
            if (hecho != null) {
                coleccion.agregarHecho(hecho);
            }
        });

        this.asignarCriteriosPertenenciaDTO(coleccion, coleccionInputDTO.getCriterios());

        if(!coleccion.getCriterios().isEmpty()) {
            coleccion.refactorizarHechosQueCumplenCriterios();
        }

        this.coleccionRepository.guardarColeccion(coleccion);

        return toOutputDTOColeccion(coleccion);
    }

    @Override
    public ColeccionOutputDTO updateColeccion(ColeccionInputDTO coleccion) {
        var coleccionExistente = this.coleccionRepository.obtenerColeccionPorTitulo(coleccion.getTitulo());

        if(coleccionExistente == null){
            return null;
        }

        coleccionExistente.setTitulo(coleccion.getTitulo());
        coleccionExistente.setDescripcion(coleccion.getDescripcion());

        coleccionExistente.getHechos().forEach(hechoExistente -> {
            var hecho = this.hechosRepository.obtenerHechoPorId(hechoExistente.getId());
            if (hecho != null) {
                coleccionExistente.agregarHecho(hecho);
            }
        });

        if(coleccion.getCriterios() != null) {
            this.asignarCriteriosPertenenciaDTO(coleccionExistente, coleccion.getCriterios());
        }

        return this.toOutputDTOColeccion(coleccionExistente);
    }

    private void asignarCriteriosPertenenciaDTO(Coleccion coleccion, CriterioPertenenciaInputDTO c) {
        c.getIdCategorias().forEach(id -> {
            var categoria = this.categoriaRepository.obtenerCategoriaPorId(id);
            if (categoria != null) {
                CriterioSegunCategoria criterio = new CriterioSegunCategoria(categoria);
                coleccion.agregarCriterio(criterio);
            }
        });

        c.getIdPaises().forEach(id -> {
            var pais = this.paisRepository.obtenerPaisPorId(id);
            if (pais != null) {
                CriterioSegunLugar criterio = new CriterioSegunLugar(pais);
                coleccion.agregarCriterio(criterio);
            }
        });

        if(c.getFechas() != null) {
            var fecha = c.getFechas();
            LocalDate fechaInicio = ParseFecha.parseFecha(fecha.getFechaInicio());
            LocalDate fechaFin = ParseFecha.parseFecha(fecha.getFechaFin());
            CriterioSegunFecha criterio = new CriterioSegunFecha(fechaInicio, fechaFin);
            coleccion.agregarCriterio(criterio);
        }
    }

    private ColeccionOutputDTO toOutputDTOColeccion(Coleccion coleccion) {
        ColeccionOutputDTO coleccionOutputDTO = new ColeccionOutputDTO();

        coleccionOutputDTO.setIdColeccion(coleccion.getId());
        coleccionOutputDTO.setTitulo(coleccion.getTitulo());
        coleccionOutputDTO.setDescripcion(coleccion.getDescripcion());

        coleccionOutputDTO.setHechos(new ArrayList<>());
        coleccion.getHechos().forEach(hecho -> {
            var hechoOutputDTO = this.toOutputDTOHecho(hecho);
            coleccionOutputDTO.getHechos().add(hechoOutputDTO);
        });

        return coleccionOutputDTO;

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
