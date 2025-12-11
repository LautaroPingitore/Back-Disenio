package utils;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;

public interface ParseFecha {

    // Definimos un formateador que acepta múltiples patrones
    static final DateTimeFormatter FORMATTER = new DateTimeFormatterBuilder()
            .appendOptional(DateTimeFormatter.ofPattern("yyyy-MM-dd")) // ISO estándar
            .appendOptional(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
            .appendOptional(DateTimeFormatter.ofPattern("yyyy/MM/dd"))
            .toFormatter();

    static Date parseFecha(String fecha) {
        if (fecha == null || fecha.trim().isEmpty()) {
            return null;
        }

        try {
            // 1. Intentamos parsear con los formatos definidos
            LocalDate localDate = LocalDate.parse(fecha, FORMATTER);

            // 2. Convertimos a java.sql.Date
            return Date.valueOf(localDate);

        } catch (DateTimeParseException e) {
            // Si falla, lanzamos tu excepción original
            throw new IllegalArgumentException("Formato de fecha inválido: " + fecha + ". Se esperaba yyyy-MM-dd, dd/MM/yyyy o yyyy/MM/dd");
        }
    }
}