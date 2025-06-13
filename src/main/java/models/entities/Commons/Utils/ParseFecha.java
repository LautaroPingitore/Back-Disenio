package models.entities.Commons.Utils;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public interface ParseFecha {
    static Date parseFecha(String fecha) {
        if(fecha == null || fecha.isEmpty()) {
            return null;
        }

        String[] listDate = fecha.split("/");
        if(listDate.length != 3) {
            throw new IllegalArgumentException("Formato de fecha inválido. Debe ser dd/MM/yyyy o yyyy/MM/dd");
        }
        int anio, mes, dia;

        if(listDate[0].length() == 4) {
            // yyyy/MM/dd
            anio = Integer.parseInt(listDate[0]);
            mes = Integer.parseInt(listDate[1]);
            dia = Integer.parseInt(listDate[2]);

        } else if(listDate[0].length() == 2){
            // dd/MM/yyyy
            anio = Integer.parseInt(listDate[2]);
            mes = Integer.parseInt(listDate[1]);
            dia = Integer.parseInt(listDate[0]);

        } else {
            throw new IllegalArgumentException("Formato de fecha inválido. Debe ser dd/MM/yyyy o yyyy/MM/dd");
        }

        LocalDate localDate = LocalDate.of(anio, mes, dia);

        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
}
