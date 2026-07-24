package com.certificado.service;

import com.certificado.dto.CertificadoRequestDTO;
import com.certificado.dto.CertificadoResponseDTO;
import com.certificado.modelo.Certificado;
import com.certificado.repository.CertificadoRepository;
import com.certificado.util.GenerarCodigoUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CertificadoService {

    @Autowired
    private CertificadoRepository repository;

    @Value("${app.base-url:http://localhost:8080}")
    private String baseUrl;

    public CertificadoResponseDTO crear(CertificadoRequestDTO request) {
        Certificado cert = new Certificado();

        Long maxId = repository.findMaxId();
        long siguiente = (maxId == null) ? 1 : maxId + 1;
        String codigo;
        do {
            codigo = String.format("CERT-%06d", siguiente++);
        } while (repository.findByCodigo(codigo).isPresent());

        cert.setCodigo(codigo);

        mapearDatos(cert, request);

        // QR con texto plano estructurado (se genera DESPUÉS de mapearDatos)
        cert.setQrUrl(generarTextoQr(cert, codigo));

        Certificado guardado = repository.save(cert);

        return CertificadoResponseDTO.fromEntity(guardado);
    }

    public List<CertificadoResponseDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(cert -> CertificadoResponseDTO.fromEntity(cert))
                .collect(Collectors.toList());
    }

    public CertificadoResponseDTO buscarPorCodigo(String codigo) {
        Certificado cert = repository.findByCodigo(codigo)
                .orElseThrow(() -> new RuntimeException("Certificado no encontrado: " + codigo));
        return CertificadoResponseDTO.fromEntity(cert);
    }

    public CertificadoResponseDTO buscarPorId(Long id) {
        Certificado cert = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificado no encontrado con ID: " + id));
        return CertificadoResponseDTO.fromEntity(cert);
    }

    public List<CertificadoResponseDTO> buscar(String termino) {
        return repository.buscar(termino)
                .stream()
                .map(cert -> CertificadoResponseDTO.fromEntity(cert))
                .collect(Collectors.toList());
    }

    public CertificadoResponseDTO actualizar(Long id, CertificadoRequestDTO request) {
        Certificado cert = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificado no encontrado con ID: " + id));

        mapearDatos(cert, request);

        // Regenerar QR con datos actualizados
        cert.setQrUrl(generarTextoQr(cert, cert.getCodigo()));

        Certificado actualizado = repository.save(cert);
        return CertificadoResponseDTO.fromEntity(actualizado);
    }

    public void eliminar(Long id) {
        Certificado cert = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificado no encontrado con ID: " + id));
        repository.delete(cert);
    }

    private String generarTextoQr(Certificado cert, String codigo) {
        return baseUrl + "/verificar.html?codigo=" + codigo;
    }

    private String nvl(String val) {
        return (val != null && !val.isBlank()) ? val.trim() : "-";
    }

    private void mapearDatos(Certificado cert, CertificadoRequestDTO req) {
        if (req.getCorrelativo() != null && !req.getCorrelativo().isBlank()) {
            cert.setCorrelativo(req.getCorrelativo().trim());
        }
        cert.setInstitucionNombre(req.getInstitucionNombre());
        cert.setInstitucionPartida(req.getInstitucionPartida());
        cert.setInstitucionDireccion(req.getInstitucionDireccion());
        cert.setInstitucionTelefono(req.getInstitucionTelefono());
        cert.setInstitucionCorreo(req.getInstitucionCorreo());
        cert.setInstitucionLogoUrl(req.getInstitucionLogoUrl());
        cert.setNombreCompleto(req.getNombreCompleto());
        cert.setDni(req.getDni());
        cert.setTipoTerreno(req.getTipoTerreno());
        cert.setMedidasTexto(req.getMedidasTexto());
        cert.setSector(req.getSector());
        cert.setManzana(req.getManzana());
        cert.setLote(req.getLote());
        cert.setArea(req.getArea());
        cert.setLinderoNorte(req.getLinderoNorte());
        cert.setLinderoSur(req.getLinderoSur());
        cert.setLinderoEste(req.getLinderoEste());
        cert.setLinderoOeste(req.getLinderoOeste());
        cert.setObservaciones(req.getObservaciones());
        cert.setLugar(req.getLugar());
        cert.setPresidenteNombre(req.getPresidenteNombre());
        cert.setSecretarioNombre(req.getSecretarioNombre());
        cert.setTesoreroNombre(req.getTesoreroNombre());
        cert.setFirmasEntidades(req.getFirmasEntidades());

        Boolean marcaAguaVal = req.getMarcaAgua();
        cert.setMarcaAgua(marcaAguaVal != null ? marcaAguaVal : false);

        String fechaStr = req.getFechaCertificado();
        if (fechaStr != null && !fechaStr.trim().isEmpty()) {
            cert.setFechaCertificado(LocalDate.parse(fechaStr.trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        } else {
            cert.setFechaCertificado(LocalDate.now());
        }
    }
}
