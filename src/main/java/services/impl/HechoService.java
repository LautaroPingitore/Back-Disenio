package services.impl;

import models.dtos.input.FiltroInputDTO;
import models.dtos.input.PageInputDTO;
import models.dtos.output.PageOutputDTO;
import models.entities.Utils.ParseFecha;
import models.entities.Utils.StringToCargaOrigen;
import models.repositories.*;
import services.IHechoService;
import models.dtos.LugarDTO;
import models.dtos.input.HechoInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.entities.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


@Service
public class HechoService implements IHechoService {

    private IHechosRepository hechosRepository;
    private ICategoriaRepository categoriaRepository;
    private IEtiquetaRepository etiquetaRepository;
    private IPaisRepository paisRepository;
    private IUsuarioRepository usuarioRepository;

    public HechoService(IHechosRepository hechosRepository,
            ICategoriaRepository categoriaRepository,
            IEtiquetaRepository etiquetaRepository,
            IPaisRepository paisRepository, IUsuarioRepository usuarioRepository) {
        this.hechosRepository = hechosRepository;
        this.categoriaRepository = categoriaRepository;
        this.etiquetaRepository = etiquetaRepository;
        this.paisRepository = paisRepository;
        this.usuarioRepository = usuarioRepository;
    }


    @Override
    public HechoOutputDTO create(HechoInputDTO hechoInputDTO) {
        Categoria categoria = this.categoriaRepository.getById(hechoInputDTO.getIdCategoria());
        Pais pais = this.paisRepository.getById(hechoInputDTO.getLugar().getIdPais());
        Lugar lugar = new Lugar(
                hechoInputDTO.getLugar().getLatitud(),
                hechoInputDTO.getLugar().getLongitud(),
                pais
        );

        Usuario usuario = null;
        if(hechoInputDTO.getIdUsuario() != null) {
            usuario = this.usuarioRepository.getById(hechoInputDTO.getIdUsuario());
        }

        Hecho hecho = new Hecho.Builder(
                hechoInputDTO.getTitulo(),
                hechoInputDTO.getDescripcion(),
                categoria,
                lugar,
                ParseFecha.parseFecha(hechoInputDTO.getFechaAcontecimiento()),
                CargaOrigen.CARGA_CONTRIBUYENTE
                )
                .multimedia(hechoInputDTO.getArchivosMultimedia())
                .usuario(usuario)
                .build();

        hechoInputDTO.getIdEtiquetas().forEach(id -> {
            var etiqueta = this.etiquetaRepository.getById(id);
            hecho.agregarEtiqueta(etiqueta);
        });

        this.hechosRepository.save(hecho);

        return this.toOutputDTO(hecho);
    }

    @Override
    public void deleteById(Long id) {
        var rta = this.hechosRepository.deleteById(id);
        if(!rta) {
            // manejo error
        }
    }

    @Override
    public PageOutputDTO getAllHechos(PageInputDTO paginacion, FiltroInputDTO filtroDTO){
        Categoria categoria = this.categoriaRepository.getById(filtroDTO.getIdCategoria().orElse(null));
        LocalDate fechaI = ParseFecha.parseFecha(filtroDTO.getFechaInicio().orElse(null));
        LocalDate fechaF = ParseFecha.parseFecha(filtroDTO.getFechaFin().orElse(null));
        Pais pais = this.paisRepository.getById(filtroDTO.getIdPais().orElse(null));
        CargaOrigen enumOrigen = StringToCargaOrigen.ParsearCargaOrigen(filtroDTO.getCargaOrigen().orElse(null));

        FiltroHecho filtro = new FiltroHecho(categoria, fechaI, fechaF, pais, enumOrigen);

        List<HechoOutputDTO> hechosOutputDTO = this.hechosRepository
                .getAllByPage(paginacion, filtro)
                .stream()
                .map(this::toOutputDTO)
                .toList();

        return new PageOutputDTO(
                paginacion.getPage(),
                paginacion.getLimit(),
                this.hechosRepository.coutAll(),
                new ArrayList<>(hechosOutputDTO));
    }

    @Override
    public HechoOutputDTO updateHecho(HechoInputDTO hecho) {
        var hechoExistente = this.hechosRepository.getByTitulo(hecho.getTitulo());
        if(hechoExistente != null){
            return null;
        }

        hechoExistente.setTitulo(hecho.getTitulo());
        hechoExistente.setDescripcion(hecho.getDescripcion());
        hechoExistente.setCategoria(this.categoriaRepository.getById(hecho.getIdCategoria()));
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