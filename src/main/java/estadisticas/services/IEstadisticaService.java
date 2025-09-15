package estadisticas.services;

import estadisticas.models.dto.api.hechos.HechoAgregacionResponse;
import estadisticas.models.dto.api.spam.SpamResponse;

import java.util.Date;
import java.util.List;

public interface IEstadisticaService {
    Boolean generarEstadisticasHechos(List<HechoAgregacionResponse> hechos);
    Boolean generarEstadisticasSpam(List<SpamResponse> spam);
    Date ultimaEjecucionEstadisticas();
}
