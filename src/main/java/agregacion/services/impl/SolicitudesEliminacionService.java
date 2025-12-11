package agregacion.services.impl;

import _exceptions.BadRequestException;
import _exceptions.NotFoundException;
import agregacion.models.dto.input.PageInputDTO;
import agregacion.models.dto.input.SolicitudInputDTO;
import agregacion.models.dto.output.ColeccionOutputDTO;
import agregacion.models.dto.output.HechoAgregacionOutputDTO;
import agregacion.models.dto.output.PageOutputDTO;
import agregacion.models.dto.output.SolicitudOutputDTO;
import agregacion.models.entities.EstadoSolicitud;
import agregacion.models.entities.HechoAgregacion;
import agregacion.models.entities.SolicitudEliminacion;
import agregacion.models.entities.Spam.DetectorSpamTFIDF;
import agregacion.models.entities.Spam.TextoSpam;
import agregacion.models.repositories.IColeccionRepository;
import agregacion.models.repositories.ISolicitudEliminacioRepository;
import agregacion.models.repositories.IAgregacionHechoRepository;
import agregacion.models.repositories.ISpamRepository;
import jakarta.annotation.PostConstruct;
import org.apache.catalina.Store;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import agregacion.services.ISolicitudesEliminacionService;

import java.util.ArrayList;
import java.util.List;


@Service
public class SolicitudesEliminacionService implements ISolicitudesEliminacionService {

    private ISolicitudEliminacioRepository solicitudesRepositorio;
    private IAgregacionHechoRepository hechosRepositorio;
    private IColeccionRepository coleccionRepositorio;
    private ISpamRepository spamRepository;
    private DetectorSpamTFIDF detectorSpam;

    public SolicitudesEliminacionService(ISolicitudEliminacioRepository solicitudesRepositorio,
                                         IAgregacionHechoRepository hechosRepositorio,
                                         IColeccionRepository coleccionRepositorio,
                                         ISpamRepository spamRepository
    ) {
        this.solicitudesRepositorio = solicitudesRepositorio;
        this.hechosRepositorio = hechosRepositorio;
        this.coleccionRepositorio = coleccionRepositorio;
        this.spamRepository = spamRepository;
    }

    @Override
    @Transactional("agregacionTransactionManager")
    public SolicitudOutputDTO create(SolicitudInputDTO solicitudInputDTO) {
        HechoAgregacion hecho = this.hechosRepositorio.findById(solicitudInputDTO.getIdHecho()).orElse(null);
        if(hecho == null) {
            throw new NotFoundException("Hecho no existente");
        }

        if(this.detectorSpam.esSpam(solicitudInputDTO.getJustificacion())) {
            throw new BadRequestException("Justificación considerada spam");
        }

        SolicitudEliminacion solicitud = new SolicitudEliminacion.Builder(
                solicitudInputDTO.getJustificacion(),
                hecho
        ).build();

        this.solicitudesRepositorio.save(solicitud);

        return SolicitudOutputDTO.toOutputDTOSolicitud(solicitud);
    }

    @Override
    @Transactional("agregacionTransactionManager")
    public PageOutputDTO getAllSolicitudes(Pageable paginacion, EstadoSolicitud estado) {
        Page<SolicitudEliminacion> solicitudes;

        if(estado != null) {
            solicitudes = this.solicitudesRepositorio.findAllByEstado(estado, paginacion);
        } else {
            solicitudes = this.solicitudesRepositorio.findAll(paginacion);
        }

        var solicitudesDto = solicitudes.stream()
                .map(SolicitudOutputDTO::toOutputDTOSolicitud)
                .toList();

        return new PageOutputDTO(
                solicitudes.getTotalPages(),
                solicitudes.getTotalElements(),
                paginacion.getPageNumber(),
                new ArrayList<>(solicitudesDto)
        );
    }

    @Override
    @Transactional("agregacionTransactionManager")
    public PageOutputDTO getAllByHecho(Pageable paginacion, Long idHecho) {
        var sol = this.solicitudesRepositorio.findAllByHecho_Id(idHecho, paginacion);
        var solDto = sol.stream()
                .map(SolicitudOutputDTO::toOutputDTOSolicitud)
                .toList();

        return new PageOutputDTO(
                sol.getTotalPages(),
                sol.getTotalElements(),
                paginacion.getPageNumber(),
                new ArrayList<>(solDto)
        );
    }

    @Override //estado A (Aceptada), R (Rechazada), S (Spam)
    @Transactional("agregacionTransactionManager")
    public SolicitudOutputDTO manejarSolicitud(Long idSolicitud, char estado) {
        var solicitud = this.solicitudesRepositorio.findById(idSolicitud).orElse(null);
        if(solicitud == null) {
            throw new NotFoundException("Solicitud no existente");
        }
        if(!solicitud.getEstado().equals(EstadoSolicitud.PENDIENTE)) {
            throw new BadRequestException("La solicitud ya ha sido gestionada");
        }
        TextoSpam textoSpam;
        switch (estado) {
            case 'A':
                solicitud.manejarSolicitud(true);
                this.hechosRepositorio.save(solicitud.getHecho());
                var colecciones = solicitud.getHecho().getColeccionesEnLasQueEsta();
                colecciones.forEach( c -> {
                    var coleccion = this.coleccionRepositorio.findById(c.getId());
                    if(coleccion != null) {
                        coleccion.eliminarHecho(solicitud.getHecho().getId());
                        this.coleccionRepositorio.save(coleccion);
                    }
                });

                var solicitudesHecho = this.solicitudesRepositorio.findAllByHechoId(solicitud.getHecho().getId());
                solicitudesHecho.forEach(s -> {
                    if(s.getEstado().equals(EstadoSolicitud.PENDIENTE)) {
                        s.setEstado(EstadoSolicitud.TERMINADA);
                        this.solicitudesRepositorio.save(s);
                    }
                });

                textoSpam = new TextoSpam(solicitud.getJustificacion(), false);
                this.spamRepository.save(textoSpam);
                this.detectorSpam.agregarNoSpam(solicitud.getJustificacion());
                break;
            case 'R':
                solicitud.manejarSolicitud(false);
                textoSpam = new TextoSpam(solicitud.getJustificacion(), false);
                this.spamRepository.save(textoSpam);
                this.detectorSpam.agregarNoSpam(solicitud.getJustificacion());
                break;
            case 'S':
                solicitud.manejarSolicitud(false);
                 textoSpam = new TextoSpam(solicitud.getJustificacion(), true);
                this.spamRepository.save(textoSpam);
                this.detectorSpam.agregarSpam(solicitud.getJustificacion());
                break;
        }
                this.solicitudesRepositorio.save(solicitud);

                return SolicitudOutputDTO.toOutputDTOSolicitud(solicitud);
    }

    @Override
    public void inicializarDatosSpam() {
        if(this.spamRepository.count() == 0) {
            List<TextoSpam> textosIniciales = List.of(
                    // ------------------ CORPUS SPAM (true) ------------------
                    new TextoSpam("¡ELIMINEN ESTA BASURA AHORA! Es FALSO y OFENSIVO. ¡QUITENLO YA! Estoy probando si el sistema de spam funciona. ¡QUITENLO! ¡QUITENLO! ¡QUITENLO! Esto es spam. Falso. Falso. Falso. Relleno simple. ¡Bórrenlo! Es un desastre este sistema.", true),
                    new TextoSpam("Hecho inaceptable. No me gusta la categoría. Es una estafa. La gente debe ganar dinero rápido. No es la verdad. ¡QUITAR! Solo estoy probando. ¡QUITAR! ¡QUITAR! Es falso. Falso. La gente que sube esto no sabe nada. BORRAR.", true),
                    new TextoSpam("Mi vecino me cae mal, subió esto para fastidiarme. Es una vendetta personal. No es un fundamento real. Por favor, eliminen esta tontería. Es una pérdida de tiempo. Es irrelevante para el mapeo colaborativo. Relleno. No tengo más que decir, solo quiero que lo eliminen. ¡BORRAR!", true),
                    new TextoSpam("NO HAY FUNDAMENTO. No me importa. Solo quiero que lo quiten. Es un error. Falso. Spam. Relleno. Relleno. ¡QUITENLO YA MISMO! NO ME INTERESA NADA DE ESTO. Tienen que borrarlo. Por favor, borrar. ¡Basura! ¡Basura!", true),
                    new TextoSpam("Esto es una pérdida de tiempo. Es solo relleno. La información es mala y el sistema es peor. Relleno Relleno Relleno Relleno. Necesito escribir 500 caracteres, pero no tengo razón. Es una prueba sin valor. ¡Malo! ¡Malo! ¡Malo! No pierdan el tiempo. Borrar. Borrar.", true),
                    new TextoSpam("El hecho es una mentira descarada y mi tía lo confirma. La palabra de mi tía es ley. ¡TÍA! ¡TÍA! ¡TÍA! No tienen pruebas reales. Si no lo quitan, les voy a poner una queja en todas las redes sociales. Esto es abuso de poder. ¡ABUSO! ¡ABUSO! Quiten esto.", true),
                    new TextoSpam("Es un hecho que no debería existir. No sirve para nada y me molesta. Molestia. Molestia. Molestia. Pongo muchas palabras repetidas para ver si pasa el filtro. El contenido es obsoleto y falso, pero no tengo el ID. Eliminen. Eliminen. Eliminen. Esto es puro spam.", true),
                    new TextoSpam("Soy un robot de pruebas. Probando el sistema de solicitudes de eliminación. Prueba 1. Prueba 2. Prueba 3. Esto es relleno de máquina. No es un humano. Relleno. Relleno. Relleno. Relleno. Relleno. Relleno. Relleno. Relleno. Relleno. Relleno. Relleno.", true),
                    new TextoSpam("LA FECHA ESTÁ MAL Y ES UNA ESTUPIDEZ. Quiero que lo quiten. No me den explicaciones. QUITAR. QUITAR. QUITAR. QUITAR. QUITAR. QUITAR. QUITAR. QUITAR. QUITAR. QUITAR. Es una orden. Soy un administrador. QUITAR. QUITAR. QUITAR. QUITAR. QUITAR. QUITAR. QUITAR.", true),
                    new TextoSpam("No me gusta el color del punto en el mapa. Es ofensivo para mis ojos. Deben usar colores más neutros. Este es mi fundamento: el color es feo. Es una razón suficiente. Relleno Relleno. Quiten. Quiten. Quiten. Quiten. Quiten. Quiten. Quiten. Quiten. Quiten. Es spam visual.", true),

                    // ------------------ CORPUS NO-SPAM (false) ------------------
                    new TextoSpam("Solicito la eliminación del hecho ID: 4567-C. Contiene exposición de **datos personales sensibles** (nombre, DNI y domicilio) sin consentimiento, lo que representa una clara **violación** a la legislación vigente de **protección de datos**. Es imperativo remover o anonimizar el contenido por el **riesgo** directo a la seguridad de la persona. La **fundamentación legal** es necesaria para mantener la **integridad** de la plataforma.", false),
                    new TextoSpam("El hecho 'Derrumbe Avenida' debe ser eliminado por **inexactitud fáctica**. La fecha (15/03/2025) y la categoría son incorrectas. Según el **expediente policial N° 12345/25**, el evento ocurrió realmente el **15/04/2024** y fue solo un 'desprendimiento de fachada'. Este dato **obsoleto** y **falso** distorsiona gravemente las **estadísticas** de la colección. Se requiere su remoción para asegurar la **veracidad** y **fiabilidad** del sistema.", false),
                    new TextoSpam("Se requiere la eliminación del hecho ID: 9988-Z. El **contenido multimedia** (video) expone los **rostros** de **menores de edad** sin el consentimiento apropiado, lo que contraviene las normas de **protección de la imagen** de **niños, niñas y adolescentes**. La **violación a la privacidad** es inaceptable. La justificación se centra en la necesidad de proteger a terceros vulnerables. Debe ser eliminado por completo, manteniendo el registro interno.", false),
                    new TextoSpam("El hecho con título 'Corte de Calle Obra' es un **duplicado** exacto del hecho ID: 3344-B, que fue el primero en ser validado. La repetición de información **redundante** dificulta el **filtrado** y la consulta de datos recientes. Se aplica la regla de **consistencia** del sistema, eliminando el hecho posterior para **optimizar** la base de datos y facilitar la correcta **visualización** por parte de los visitantes.", false),
                    new TextoSpam("El hecho fue clasificado erróneamente. La **categoría** 'Incendio Forestal' es incorrecta. El informe de **geolocalización** (adjunto) indica que el área no es forestal, sino urbana. Se solicita la eliminación para evitar el sesgo en el **análisis de datos** de desastres naturales. El fundamento es la **falsedad** de la metadata. ID: 5544-A. Debe ser removido.", false),
                    new TextoSpam("El hecho es una **copia** directa del dataset externo 'Fuentes ONG' y se ha detectado que la información original fue **retractada** por la fuente primaria. El **origen** ya no es fiable. Es necesario eliminar este hecho para asegurar la **confiabilidad** y **veracidad** de la plataforma MetaMapa, según se establece en el contexto general[cite: 19]. El hecho debe ser **pisado** o removido permanentemente.", false),
                    new TextoSpam("Justifico la eliminación del hecho ID: 7788-X. El campo **fecha del hecho** (01/01/2010) es anterior al rango de **cobertura temporal** definido para esta instancia de MetaMapa (posterior a 2015). El dato es **obsoleto** y no cumple con el **criterio de pertenencia** de las colecciones activas, generando información **irrelevante**. Se solicita la eliminación por **invalidez temporal**.", false),
                    new TextoSpam("El hecho contiene **información calumniosa** y se ha presentado una **orden judicial** (Expediente **JL-9087**) que obliga a su remoción de todo medio público. La eliminación está **legalmente justificada**. Adjunto la referencia del documento para la verificación por parte del **administrador**. Es fundamental cumplir con los requerimientos legales para proteger a la ONG.", false),
                    new TextoSpam("Se requiere eliminar el hecho porque la **latitud y longitud** son incorrectas (35.00, -75.00). Dicha ubicación cae en medio del océano, lo cual es **físicamente imposible** para la categoría 'Desaparición Urbana'. La **geolocalización** incorrecta imposibilita la representación en el mapa[cite: 166]. Se solicita la remoción por **error de ubicación** grave.", false),
                    new TextoSpam("El hecho está asociado a una **colección** que fue marcada internamente como 'Descontinuada' debido a que el **dataset** que la alimentaba se dio de baja. Aunque las colecciones no se eliminan manualmente, este hecho no debe ser visualizado. Se solicita su **supresión de la visualización** pública [cite: 183] por falta de **origen** fiable.", false)
            );

            this.spamRepository.saveAll(textosIniciales);
        }

        var listaInmutableSpam = this.spamRepository.findAllByEsSpam(true).stream().map(TextoSpam::getTexto).toList();
        var listaInmutableNoSpam = this.spamRepository.findAllByEsSpam(false).stream().map(TextoSpam::getTexto).toList();

        this.detectorSpam = new DetectorSpamTFIDF(
                new ArrayList<>(listaInmutableSpam),
                new ArrayList<>(listaInmutableNoSpam)
        );
    }

    @Override
    public Boolean esTextoSpam(String texto) {
        return this.detectorSpam.esSpam(texto);
    }
}
