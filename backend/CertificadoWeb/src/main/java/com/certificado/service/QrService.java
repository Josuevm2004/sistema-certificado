package com.certificado.service;

import org.springframework.stereotype.Service;

@Service
public class QrService {

    public String generarQrUrl(String contenido) {
        return "https://api.qrserver.com/v1/create-qr-code/?size=150x150&data="
                + contenido.replace(" ", "%20");
    }

    public String generarQrBase64(String contenido) {
        return generarQrUrl(contenido);
    }
}
