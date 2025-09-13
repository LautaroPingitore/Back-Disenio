package agregacion.services.impl;

import agregacion.models.entities.EstadoSolicitud;
import agregacion.models.entities.Spam.TextoSpam;
import agregacion.models.repositories.ISolicitudEliminacioRepository;
import agregacion.models.repositories.ISpamRepository;
import agregacion.services.ISpamService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class SpamService implements ISpamService {
    private ISpamRepository spamRepository;
    private ISolicitudEliminacioRepository solicitudesRepositorio;


    public SpamService(ISpamRepository spamRepository,ISolicitudEliminacioRepository solicitudesRepositorio) {
        this.spamRepository = spamRepository;
        this.solicitudesRepositorio = solicitudesRepositorio;
    }

    @Override
    public Void marcarComoSpam(Long idSolicitud) {
        var solicitud = this.solicitudesRepositorio.findById(idSolicitud).orElse(null);
        if(solicitud == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Solicitud no existente"
            );
        }
        solicitud.setEstado(EstadoSolicitud.RECHAZADA); //MARCO COMO RECHAZADA
        var textoSpam = new TextoSpam(solicitud.getJustificacion(), true);
        this.spamRepository.save(textoSpam); // GUARDO LA JUSTIFICACION COMO SPAM PARA LUEGO DETECTARLA

        //TODO: SEGURO FALTAN CONSECUENCIAS DE MARCAR COMO SPAM?


        this.solicitudesRepositorio.save(solicitud);
        return null;
    }
}
