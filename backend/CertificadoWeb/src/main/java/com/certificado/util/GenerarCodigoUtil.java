package com.certificado.util;

public class GenerarCodigoUtil {

    public static String generar(Long ultimoId) {
        long siguiente = (ultimoId == null) ? 1 : ultimoId + 1;
        return String.format("CERT-%06d", siguiente);
    }
}
