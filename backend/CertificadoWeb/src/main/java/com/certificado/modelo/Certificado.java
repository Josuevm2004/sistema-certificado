package com.certificado.modelo;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "certificados")
public class Certificado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String codigo;

    @Column(length = 80)
    private String correlativo;

    @Column(name = "institucion_nombre")
    private String institucionNombre;

    @Column(name = "institucion_partida", length = 100)
    private String institucionPartida;

    @Column(name = "institucion_direccion")
    private String institucionDireccion;

    @Column(name = "institucion_telefono", length = 50)
    private String institucionTelefono;

    @Column(name = "institucion_correo", length = 150)
    private String institucionCorreo;

    @Column(name = "institucion_logo_url", length = 500)
    private String institucionLogoUrl;

    @Column(name = "nombre_completo", nullable = false)
    private String nombreCompleto;

    @Column(length = 20)
    private String dni;

    @Column(length = 150)
    private String sector;

    @Column(length = 50)
    private String manzana;

    @Column(length = 50)
    private String lote;

    @Column(length = 100)
    private String area;

    @Column(name = "tipo_terreno", length = 80)
    private String tipoTerreno;

    @Column(name = "medidas_texto", length = 120)
    private String medidasTexto;

    @Column(name = "lindero_norte")
    private String linderoNorte;

    @Column(name = "lindero_sur")
    private String linderoSur;

    @Column(name = "lindero_este")
    private String linderoEste;

    @Column(name = "lindero_oeste")
    private String linderoOeste;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    private String observaciones;

    @Column(length = 150)
    private String lugar;

    @Column(name = "fecha_certificado")
    private LocalDate fechaCertificado;

    @Column(name = "presidente_nombre", length = 200)
    private String presidenteNombre;

    @Column(name = "secretario_nombre", length = 200)
    private String secretarioNombre;

    @Column(name = "tesorero_nombre", length = 200)
    private String tesoreroNombre;

    @Column(name = "firmas_entidades", length = 120)
    private String firmasEntidades;

    @Column(name = "marca_agua")
    private Boolean marcaAgua = false;

    @Column(name = "qr_url", length = 500)
    private String qrUrl;

    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    public Certificado() {
    }

    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        fechaActualizacion = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCorrelativo() {
        return correlativo;
    }

    public void setCorrelativo(String correlativo) {
        this.correlativo = correlativo;
    }

    public String getInstitucionNombre() {
        return institucionNombre;
    }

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

    public String getTipoTerreno() {
        return tipoTerreno;
    }

    public void setTipoTerreno(String tipoTerreno) {
        this.tipoTerreno = tipoTerreno;
    }

    public String getMedidasTexto() {
        return medidasTexto;
    }

    public void setMedidasTexto(String medidasTexto) {
        this.medidasTexto = medidasTexto;
    }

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

    public LocalDate getFechaCertificado() {
        return fechaCertificado;
    }

    public void setFechaCertificado(LocalDate fechaCertificado) {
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

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
}
