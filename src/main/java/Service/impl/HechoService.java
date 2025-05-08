package Service.impl;

import Service.IHechoService;
import models.dtos.LugarDTO;
import models.dtos.input.HechoInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.entities.CargaOrigen;
import models.entities.Hecho;
import models.entities.Lugar;
import models.entities.Pais;
import models.entities.Utils.ParseFecha;
import models.repositories.ICategoriaRepository;
import models.repositories.IEtiquetaRepository;
import models.repositories.IHechosRepository;
import models.repositories.IPaisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
    public List <HechoOutputDTO> getAllHechos(){
        List <Hecho> hechos = this.hechosRepository.obtenerHechos();
        return null;
    }

    @Override
    public void updateHecho(Hecho hecho) {

    }


    private HechoOutputDTO toOutputDTO(Hecho hecho) {
        HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
        hechoOutputDTO.setTitulo(hecho.getTitulo());
        hechoOutputDTO.setArchivosMultimedia(hecho.getMultimedia());
        hechoOutputDTO.setIdCategoria(hecho.getCategoria().getId());
        hechoOutputDTO.setDescripcion(hecho.getDescripcion());

        LugarDTO lugar = new LugarDTO();
        lugar.setLatitud(hecho.getLugar().getLatitud());
        lugar.setLongitud(hecho.getLugar().getLongitud());
        lugar.setIdPais(hecho.getLugar().getPais().getId());

        hechoOutputDTO.setLugar(lugar);

        return hechoOutputDTO;
    }
}