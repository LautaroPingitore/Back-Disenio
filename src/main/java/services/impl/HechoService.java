package services.impl;

import models.entities.Utils.StringToCargaOrigen;
import services.IHechoService;
import models.dtos.LugarDTO;
import models.dtos.input.HechoInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.entities.*;
import models.entities.Utils.ParseFecha;
import models.repositories.ICategoriaRepository;
import models.repositories.IEtiquetaRepository;
import models.repositories.IHechosRepository;
import models.repositories.IPaisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.List;


@Service
public class HechoService implements IHechoService {
    @Autowired
    private IHechosRepository hechosRepository;

    @Autowired
    private ICategoriaRepository categoriaRepository;

    @Autowired
    private IEtiquetaRepository etiquetaRepository;

    @Autowired
    private IPaisRepository paisRepository;


    @Override
    public HechoOutputDTO crear(HechoInputDTO hechoInputDTO) {
        var categoria = this.categoriaRepository.obtenerCategoriaPorId(hechoInputDTO.getIdCategoria());
        Pais pais = this.paisRepository.obtenerPaisPorId(hechoInputDTO.getLugar().getIdPais());
        Lugar lugar = new Lugar(
                hechoInputDTO.getLugar().getLatitud(),
                hechoInputDTO.getLugar().getLongitud(),
                pais
        );

        var hecho = new Hecho();
        hecho.setTitulo(hechoInputDTO.getTitulo());
        hecho.setDescripcion(hechoInputDTO.getDescripcion());
        hecho.setCategoria(categoria);
        hecho.setLugar(lugar);
        hecho.setFechaAcontecimiento(ParseFecha.parseFecha(hechoInputDTO.getFechaAcontecimiento()));
        hecho.setCargaOrigen(CargaOrigen.CARGA_CONTRIBUYENTE);

        hechoInputDTO.getIdEtiquetas().forEach(id -> {
            var etiqueta = this.etiquetaRepository.obtenerEtiquetaPorId(id);
            hecho.agregarEtiqueta(etiqueta);
        });

        if(hechoInputDTO.getArchivosMultimedia().isPresent()) {
            hecho.setMultimedia(hechoInputDTO.getArchivosMultimedia());
        }

        this.hechosRepository.guardarHecho(hecho);

        return this.toOutputDTO(hecho);
    }

    @Override
    public void eliminarHecho(Long id) {
        var rta = this.hechosRepository.eliminarHechoPorId(id);
        if(!rta) {
            // manejo error
        }
    }

    @Override
    public List <HechoOutputDTO> getAllHechos(Long idCategoria, String fechaInicio, String fechaFin, Long idPais, String cargaOrigen){
        Categoria categoria = this.categoriaRepository.obtenerCategoriaPorId(idCategoria);
        LocalDate fechaI = ParseFecha.parseFecha(fechaInicio);
        LocalDate fechaF = ParseFecha.parseFecha(fechaFin);
        Pais pais = this.paisRepository.obtenerPaisPorId(idPais);
        CargaOrigen enumOrigen = StringToCargaOrigen.toEnum(cargaOrigen);

        FiltroHecho filtro = new FiltroHecho(categoria, fechaI, fechaF, pais, enumOrigen);

        return this.hechosRepository
                .obtenerHechos(filtro)
                .stream()
                .map(this::toOutputDTO)
                .toList();
    }

    @Override
    public HechoOutputDTO updateHecho(HechoInputDTO hecho) {
        var hechoExistente = this.hechosRepository.obtenerHechoPorNombre(hecho.getTitulo());
        if(hechoExistente != null){
            return null;
        }

        hechoExistente.setTitulo(hecho.getTitulo());
        hechoExistente.setDescripcion(hecho.getDescripcion());
        hechoExistente.setCategoria(this.categoriaRepository.obtenerCategoriaPorId(hecho.getIdCategoria()));
        //hechoExistente.setLugar();
        hechoExistente.setFechaAcontecimiento(LocalDate.parse(hecho.getFechaAcontecimiento()));
        //hechoExistente.setEtiquetas();

        return this.toOutputDTO(hechoExistente);
    }

    private HechoOutputDTO toOutputDTO(Hecho hecho) {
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