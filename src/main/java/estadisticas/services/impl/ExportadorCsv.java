package estadisticas.services.impl;

import _exceptions.IoException;
import com.opencsv.CSVWriter;
import estadisticas.models.entities.CantSpam;
import estadisticas.models.repositories.*;
import estadisticas.services.IExportadorService;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.Writer;
import java.util.List;

@Service
public class ExportadorCsv implements IExportadorService {
    private JdbcTemplate jdbcTemplate;
    private ICantSpamRepository cantSpamRepository;
    private ICategoriaConMasHechosRepository categoriaConMasHechosRepository;
    private IHoraHechosSegunCategoriaRepository horaHechosSegunCategoriaRepository;
    private IProvinciaConMasHechosConCategoria provinciaConMasHechosConCategoria;
    private IProvinciaConMasHechosEnColeccion provinciaConMasHechosEnColeccion;

    public ExportadorCsv(JdbcTemplate jdbcTemplate, ICantSpamRepository cantSpamRepository,
                         ICategoriaConMasHechosRepository categoriaConMasHechosRepository,
                         IHoraHechosSegunCategoriaRepository horaHechosSegunCategoriaRepository,
                         IProvinciaConMasHechosConCategoria provinciaConMasHechosConCategoria,
                         IProvinciaConMasHechosEnColeccion provinciaConMasHechosEnColeccion
    ) {
        this.jdbcTemplate = jdbcTemplate;
        this.cantSpamRepository = cantSpamRepository;
        this.categoriaConMasHechosRepository = categoriaConMasHechosRepository;
        this.horaHechosSegunCategoriaRepository = horaHechosSegunCategoriaRepository;
        this.provinciaConMasHechosConCategoria = provinciaConMasHechosConCategoria;
        this.provinciaConMasHechosEnColeccion = provinciaConMasHechosEnColeccion;
    }

    @Override
    public void exportTabla(String nombreTabla, Writer writer) throws IOException {
        try (CSVWriter csvWriter = new CSVWriter(writer)) {
            switch(nombreTabla) {
                case "spam":
                    String[] headerSpam = {"id", "fechaCalculo", "cantSpam", "cantNoSpam"};
                    csvWriter.writeNext(headerSpam);

                    List<CantSpam> cantSpams = this.cantSpamRepository.findAll();
                    for(CantSpam cs : cantSpams) {
                        String[] fila = {
                                String.valueOf(cs.getId()),
                                cs.getFechaCalculo().toString(),
                                String.valueOf(cs.getCantSpam()),
                                String.valueOf(cs.getCantNoSpam())
                        };
                        csvWriter.writeNext(fila);
                    }
                    break;

                    // TODO

                default:
                    // Si el nombre de la tabla no coincide con ninguno, lanzamos un error.
                    throw new IllegalArgumentException("Nombre de tabla no válido para exportación: " + nombreTabla);
            }
        }

    }
}
