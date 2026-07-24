package com.certificado.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FechasUtil {

    private static final Locale ES = new Locale("es", "PE");

    public static String formatoLargo(LocalDate fecha) {
        if (fecha == null) return "";
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("d 'de' MMMM 'del' yyyy", ES);
        return fecha.format(fmt);
    }

    public static String formatoCorto(LocalDate fecha) {
        if (fecha == null) return "";
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }
}
