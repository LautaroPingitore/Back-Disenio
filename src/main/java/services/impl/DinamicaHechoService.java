package services.impl;

import models.dtos.input.HechoInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.entities.*;
import models.entities.Utils.ParseFecha;
import models.repositories.ICategoriaRepository;
import models.repositories.IHechosRepository;
import models.repositories.IPaisRepository;
import org.springframework.stereotype.Service;

@Service
public class DinamicaHechoService {
    private IHechosRepository hechosRepository;
    private ICategoriaRepository categoriaRepository;
    private IPaisRepository paisRepository;

    public DinamicaHechoService(IHechosRepository hechosRepository, ICategoriaRepository coleccionRepository, IPaisRepository paisRepository) {
        this.hechosRepository = hechosRepository;
        this.categoriaRepository = coleccionRepository;
        this.paisRepository = paisRepository;
    }

    public HechoOutputDTO crear(HechoInputDTO hechoInputDTO, Long idUsuario) {
        // TODO: Se obtiene el usuario en base a su id
        Categoria categoria = this.categoriaRepository.obtenerCategoriaPorId(hechoInputDTO.getIdCategoria());
        Pais pais = this.paisRepository.obtenerPaisPorId(hechoInputDTO.getLugar().getIdPais());
        Lugar lugar = new Lugar(
                hechoInputDTO.getLugar().getLatitud(),
                hechoInputDTO.getLugar().getLongitud(),
                pais
        );

        Hecho hecho = new Hecho.Builder(
                hechoInputDTO.getTitulo(),
                hechoInputDTO.getDescripcion(),
                categoria,
                lugar,
                ParseFecha.parseFecha(hechoInputDTO.getFechaAcontecimiento()),
                CargaOrigen.CARGA_CONTRIBUYENTE
        ).usuario(new Usuario("AA")).build();
        
        this.hechosRepository.guardarHecho(hecho);
        
        // TODO: Ver si hay alguna forma de hacer la funcion toDTO global
        return new HechoOutputDTO();
    }

    public HechoOutputDTO update(Long idHecho, HechoInputDTO hechoInputDTO, Long idUsuario) {
        // TODO: Obtener el usuario
        Usuario usuario = new Usuario("AA");
        if(usuario == null || usuario.getRol() != Rol.CONTRIBUYENTE) {
            return null;
        }
        
        Hecho hecho = this.hechosRepository.obtenerHechoPorId(idHecho);
        if(hecho == null) {
            return null;
        }
        
        hecho.setTitulo(hechoInputDTO.getTitulo());
        hecho.setDescripcion(hechoInputDTO.getDescripcion());

        Categoria categoria = this.categoriaRepository.obtenerCategoriaPorId(hechoInputDTO.getIdCategoria());
        hecho.setCategoria(categoria);

        Pais pais = this.paisRepository.obtenerPaisPorId(hechoInputDTO.getLugar().getIdPais());
        Lugar lugar = new Lugar(
                hechoInputDTO.getLugar().getLatitud(),
                hechoInputDTO.getLugar().getLongitud(),
                pais
        );
        hecho.setLugar(lugar);

        hecho.setFechaAcontecimiento(ParseFecha.parseFecha(hechoInputDTO.getFechaAcontecimiento()));

        // TODO: Mapear a DTO el hecho actualizado
        this.hechosRepository.updateHecho(idHecho, hecho);
        return null;
    }
}
