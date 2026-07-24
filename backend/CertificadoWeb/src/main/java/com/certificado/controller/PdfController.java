package com.certificado.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PdfController {

    @GetMapping("/verificar/{codigo}")
    public String verificar(@PathVariable String codigo) {
        return "redirect:/verificar.html?codigo=" + codigo;
    }
}
