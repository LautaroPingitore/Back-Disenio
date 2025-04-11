package entities;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CriterioDePertenencia {
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Categoria categoria;
    private Lugar lugar;
}
