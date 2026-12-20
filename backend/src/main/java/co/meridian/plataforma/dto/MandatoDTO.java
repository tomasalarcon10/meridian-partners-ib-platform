package co.meridian.plataforma.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class MandatoDTO {
    private Long id;
    private Long version;
    private String nombreClave;
    private String tipo;
    private LocalDate fechaFirma;
    private BigDecimal valorEmpresaEsperado;
    private BigDecimal retainerMensual;
    private BigDecimal porcentajeExito;
    private String estado;
    private Long clienteId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getNombreClave() { return nombreClave; }
    public void setNombreClave(String v) { this.nombreClave = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public LocalDate getFechaFirma() { return fechaFirma; }
    public void setFechaFirma(LocalDate v) { this.fechaFirma = v; }
    public BigDecimal getValorEmpresaEsperado() { return valorEmpresaEsperado; }
    public void setValorEmpresaEsperado(BigDecimal v) { this.valorEmpresaEsperado = v; }
    public BigDecimal getRetainerMensual() { return retainerMensual; }
    public void setRetainerMensual(BigDecimal v) { this.retainerMensual = v; }
    public BigDecimal getPorcentajeExito() { return porcentajeExito; }
    public void setPorcentajeExito(BigDecimal v) { this.porcentajeExito = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long v) { this.clienteId = v; }
}
