package agregacion.services;

import agregacion.models.dto.output.SpamOutputDTO;

import java.sql.Date;
import java.util.List;

public interface ISpamService {
    Void marcarComoSpam(Long idSolicitud);
    SpamOutputDTO getAllSpam(Date desdeFecha);
}
