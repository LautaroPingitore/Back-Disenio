package estadisticas.services.impl;

import com.opencsv.CSVWriter;
import estadisticas.models.entities.*;
import estadisticas.models.repositories.*;
import estadisticas.services.IExportadorService;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.Writer;
import java.util.List;

@Service
public class ExportadorCsv implements IExportadorService {
    private ICantSpamRepository cantSpamRepository;
    private ICategoriaConMasHechosRepository categoriaConMasHechosRepository;
    private IHoraHechosSegunCategoriaRepository horaHechosSegunCategoriaRepository;
    private IProvinciaConMasHechosConCategoria provinciaConMasHechosConCategoria;
    private IProvinciaConMasHechosEnColeccion provinciaConMasHechosEnColeccion;

    public ExportadorCsv(ICantSpamRepository cantSpamRepository,
                         ICategoriaConMasHechosRepository categoriaConMasHechosRepository,
                         IHoraHechosSegunCategoriaRepository horaHechosSegunCategoriaRepository,
                         IProvinciaConMasHechosConCategoria provinciaConMasHechosConCategoria,
                         IProvinciaConMasHechosEnColeccion provinciaConMasHechosEnColeccion
    ) {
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

                case "categoria_mas_hechos":
                    String[] headerCategoria = {"id", "fechaCalculo", "categoria", "cantidad"};
                    csvWriter.writeNext(headerCategoria);

                    List<CategoriaConMasHechos> categorias = this.categoriaConMasHechosRepository.findAll();
                    for(CategoriaConMasHechos cch : categorias) {
                        String[] fila = {
                                String.valueOf(cch.getId()),
                                cch.getFechaCalculo().toString(),
                                cch.getCategoria(),
                                String.valueOf(cch.getCantidad())
                        };
                        csvWriter.writeNext(fila);
                    }
                    break;

                case "hora_hechos_categoria":
                    String[] headerHora = {"id", "fechaCalculo", "categoria", "hora", "cantidad"};
                    csvWriter.writeNext(headerHora);

                    List<HoraHechosSegunCategoria> horas = this.horaHechosSegunCategoriaRepository.findAll();
                    for(HoraHechosSegunCategoria hhsc : horas) {
                        String[] fila = {
                                String.valueOf(hhsc.getId()),
                                hhsc.getFechaCalculo().toString(),
                                hhsc.getCategoria(),
                                String.valueOf(hhsc.getHora()),
                                String.valueOf(hhsc.getCantidad())
                        };
                        csvWriter.writeNext(fila);
                    }
                    break;

                case "provincia_mas_hechos_categoria":
                    String[] headerProvinciaCategoria = {"id", "fechaCalculo", "categoria", "provincia", "cantidad"};
                    csvWriter.writeNext(headerProvinciaCategoria);

                    List<ProvinciaConMasHechosConCategoria> provCatList = this.provinciaConMasHechosConCategoria.findAll();
                    for(ProvinciaConMasHechosConCategoria pcmhc : provCatList) {
                        String[] fila = {
                                String.valueOf(pcmhc.getId()),
                                pcmhc.getFechaCalculo().toString(),
                                pcmhc.getCategoria(),
                                pcmhc.getProvincia(),
                                String.valueOf(pcmhc.getCantidad())
                        };
                        csvWriter.writeNext(fila);
                    }
                    break;

                case "provincia_mas_hechos_coleccion":
                    String[] headerProvinciaColeccion = {"id", "fechaCalculo", "idColeccion", "provincia", "cantidad"};
                    csvWriter.writeNext(headerProvinciaColeccion);

                    List<ProvinciaConMasHechosEnColeccion> provColList = this.provinciaConMasHechosEnColeccion.findAll();
                    for(ProvinciaConMasHechosEnColeccion pcmhec : provColList) {
                        String[] fila = {
                                String.valueOf(pcmhec.getId()),
                                pcmhec.getFechaCalculo().toString(),
                                pcmhec.getIdColeccion(),
                                pcmhec.getProvincia(),
                                String.valueOf(pcmhec.getCantidad())
                        };
                        csvWriter.writeNext(fila);
                    }
                    break;

                default:
                    throw new IllegalArgumentException("Nombre de tabla no válido para exportación: " + nombreTabla);
            }
        }
    }
}