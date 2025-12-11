package estadisticas.services;

import java.io.IOException;
import java.io.Writer;

public interface IExportadorService {
    void exportTabla(String nombreTabla, Writer writer) throws IOException;
}
