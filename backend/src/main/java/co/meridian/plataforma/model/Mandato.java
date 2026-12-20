package co.meridian.plataforma.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Mandato extends BaseEntity {
    private String nombreClave;
    private String tipo;
    private LocalDate fechaFirma;
    @Column(precision = 19, scale = 4)
    private BigDecimal valorEmpresaEsperado;
    @Column(precision = 19, scale = 4)
    private BigDecimal retainerMensual;
    @Column(precision = 19, scale = 4)
    private BigDecimal porcentajeExito;
    private String estado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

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
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente v) { this.cliente = v; }
}
