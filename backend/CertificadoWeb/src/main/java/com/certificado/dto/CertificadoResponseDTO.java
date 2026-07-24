package com.certificado.dto;

import com.certificado.modelo.Certificado;
import java.time.format.DateTimeFormatter;

public class CertificadoResponseDTO {

    private Long id;
    private String codigo;
    private String correlativo;

    private String institucionNombre;
    private String institucionPartida;
    private String institucionDireccion;
    private String institucionTelefono;
    private String institucionCorreo;
    private String institucionLogoUrl;

    private String nombreCompleto;
    private String dni;

    private String sector;
    private String manzana;
    private String lote;
    private String area;
    private String tipoTerreno;
    private String medidasTexto;

    private String linderoNorte;
    private String linderoSur;
    private String linderoEste;
    private String linderoOeste;

    private String observaciones;

    private String lugar;
    private String fechaCertificado;

    private String presidenteNombre;
    private String secretarioNombre;
    private String tesoreroNombre;
    private String firmasEntidades;

    private Boolean marcaAgua;
    private String qrUrl;

    private String fechaCreacion;
    private String fechaActualizacion;

    public CertificadoResponseDTO() {
    }

    public static CertificadoResponseDTO fromEntity(Certificado c) {
        CertificadoResponseDTO dto = new CertificadoResponseDTO();
        dto.setId(c.getId());
        dto.setCodigo(c.getCodigo());
        dto.setCorrelativo(c.getCorrelativo());
        dto.setInstitucionNombre(c.getInstitucionNombre());
        dto.setInstitucionPartida(c.getInstitucionPartida());
        dto.setInstitucionDireccion(c.getInstitucionDireccion());
        dto.setInstitucionTelefono(c.getInstitucionTelefono());
        dto.setInstitucionCorreo(c.getInstitucionCorreo());
        dto.setInstitucionLogoUrl(c.getInstitucionLogoUrl());
        dto.setNombreCompleto(c.getNombreCompleto());
        dto.setDni(c.getDni());
        dto.setSector(c.getSector());
        dto.setManzana(c.getManzana());
        dto.setLote(c.getLote());
        dto.setArea(c.getArea());
        dto.setTipoTerreno(c.getTipoTerreno());
        dto.setMedidasTexto(c.getMedidasTexto());
        dto.setLinderoNorte(c.getLinderoNorte());
        dto.setLinderoSur(c.getLinderoSur());
        dto.setLinderoEste(c.getLinderoEste());
        dto.setLinderoOeste(c.getLinderoOeste());
        dto.setObservaciones(c.getObservaciones());
        dto.setLugar(c.getLugar());
        dto.setPresidenteNombre(c.getPresidenteNombre());
        dto.setSecretarioNombre(c.getSecretarioNombre());
        dto.setTesoreroNombre(c.getTesoreroNombre());
        dto.setFirmasEntidades(c.getFirmasEntidades());
        dto.setMarcaAgua(c.getMarcaAgua());
        dto.setQrUrl(c.getQrUrl());

        DateTimeFormatter dateFmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter dateTimeFmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        if (c.getFechaCertificado() != null) {
            dto.setFechaCertificado(c.getFechaCertificado().format(dateFmt));
        }
        if (c.getFechaCreacion() != null) {
            dto.setFechaCreacion(c.getFechaCreacion().format(dateTimeFmt));
        }
        if (c.getFechaActualizacion() != null) {
            dto.setFechaActualizacion(c.getFechaActualizacion().format(dateTimeFmt));
        }

        return dto;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getCorrelativo() { return correlativo; }
    public void setCorrelativo(String correlativo) { this.correlativo = correlativo; }

    public String getInstitucionNombre() { return institucionNombre; }

    public void setInstitucionNombre(String institucionNombre) {
        this.institucionNombre = institucionNombre;
    }

    public String getInstitucionPartida() {
        return institucionPartida;
    }

    public void setInstitucionPartida(String institucionPartida) {
        this.institucionPartida = institucionPartida;
    }

    public String getInstitucionDireccion() {
        return institucionDireccion;
    }

    public void setInstitucionDireccion(String institucionDireccion) {
        this.institucionDireccion = institucionDireccion;
    }

    public String getInstitucionTelefono() {
        return institucionTelefono;
    }

    public void setInstitucionTelefono(String institucionTelefono) {
        this.institucionTelefono = institucionTelefono;
    }

    public String getInstitucionCorreo() {
        return institucionCorreo;
    }

    public void setInstitucionCorreo(String institucionCorreo) {
        this.institucionCorreo = institucionCorreo;
    }

    public String getInstitucionLogoUrl() {
        return institucionLogoUrl;
    }

    public void setInstitucionLogoUrl(String institucionLogoUrl) {
        this.institucionLogoUrl = institucionLogoUrl;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getTipoTerreno() { return tipoTerreno; }
    public void setTipoTerreno(String v) { this.tipoTerreno = v; }

    public String getMedidasTexto() { return medidasTexto; }
    public void setMedidasTexto(String v) { this.medidasTexto = v; }

    public String getLinderoNorte() {
        return linderoNorte;
    }

    public void setLinderoNorte(String linderoNorte) {
        this.linderoNorte = linderoNorte;
    }

    public String getLinderoSur() {
        return linderoSur;
    }

    public void setLinderoSur(String linderoSur) {
        this.linderoSur = linderoSur;
    }

    public String getLinderoEste() {
        return linderoEste;
    }

    public void setLinderoEste(String linderoEste) {
        this.linderoEste = linderoEste;
    }

    public String getLinderoOeste() {
        return linderoOeste;
    }

    public void setLinderoOeste(String linderoOeste) {
        this.linderoOeste = linderoOeste;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getFechaCertificado() {
        return fechaCertificado;
    }

    public void setFechaCertificado(String fechaCertificado) {
        this.fechaCertificado = fechaCertificado;
    }

    public String getPresidenteNombre() {
        return presidenteNombre;
    }

    public void setPresidenteNombre(String presidenteNombre) {
        this.presidenteNombre = presidenteNombre;
    }

    public String getSecretarioNombre() {
        return secretarioNombre;
    }

    public void setSecretarioNombre(String secretarioNombre) {
        this.secretarioNombre = secretarioNombre;
    }

    public String getTesoreroNombre() {
        return tesoreroNombre;
    }

    public void setTesoreroNombre(String tesoreroNombre) {
        this.tesoreroNombre = tesoreroNombre;
    }

    public String getFirmasEntidades() {
        return firmasEntidades;
    }

    public void setFirmasEntidades(String firmasEntidades) {
        this.firmasEntidades = firmasEntidades;
    }

    public Boolean getMarcaAgua() {
        return marcaAgua;
    }

    public void setMarcaAgua(Boolean marcaAgua) {
        this.marcaAgua = marcaAgua;
    }

    public String getQrUrl() {
        return qrUrl;
    }

    public void setQrUrl(String qrUrl) {
        this.qrUrl = qrUrl;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(String fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
}
