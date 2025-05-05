package models.entities.Utils;

import java.time.LocalDate;

public interface ParseFecha {
    static LocalDate parseFecha(String fecha) {
        String[] listDate = fecha.split("/");
        Integer anio = Integer.parseInt(listDate[2]);
        Integer mes = Integer.parseInt(listDate[1]);
        Integer dia = Integer.parseInt(listDate[0]);

        return LocalDate.of(anio, mes, dia);
    }
}
