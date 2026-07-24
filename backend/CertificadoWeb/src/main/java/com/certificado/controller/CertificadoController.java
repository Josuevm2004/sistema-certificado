package com.certificado.controller;

import com.certificado.dto.CertificadoRequestDTO;
import com.certificado.dto.CertificadoResponseDTO;
import com.certificado.service.CertificadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/certificados")
public class CertificadoController {

    @Autowired
    private CertificadoService service;

    @PostMapping
    public ResponseEntity<CertificadoResponseDTO> crear(@RequestBody CertificadoRequestDTO request) {
        CertificadoResponseDTO response = service.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<CertificadoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CertificadoResponseDTO> buscarPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.buscarPorId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<CertificadoResponseDTO> buscarPorCodigo(@PathVariable String codigo) {
        try {
            return ResponseEntity.ok(service.buscarPorCodigo(codigo));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<CertificadoResponseDTO>> buscar(@RequestParam String termino) {
        return ResponseEntity.ok(service.buscar(termino));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CertificadoResponseDTO> actualizar(
            @PathVariable Long id,
            @RequestBody CertificadoRequestDTO request) {
        try {
            return ResponseEntity.ok(service.actualizar(id, request));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminar(@PathVariable Long id) {
        try {
            service.eliminar(id);
            return ResponseEntity.ok(Map.of("mensaje", "Certificado eliminado correctamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
