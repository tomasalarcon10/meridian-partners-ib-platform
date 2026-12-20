package co.meridian.plataforma.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Interaccion extends BaseEntity {
    private String tipo;
    private LocalDate fecha;
    @Column(precision = 19, scale = 4)
    private BigDecimal precioMin;
    @Column(precision = 19, scale = 4)
    private BigDecimal precioMax;
    @Column(length = 2000)
    private String condiciones;
    private String estado;
    private Boolean aprobadaComite;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contraparte_id")
    private Contraparte contraparte;

    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public BigDecimal getPrecioMin() { return precioMin; }
    public void setPrecioMin(BigDecimal v) { this.precioMin = v; }
    public BigDecimal getPrecioMax() { return precioMax; }
    public void setPrecioMax(BigDecimal v) { this.precioMax = v; }
    public String getCondiciones() { return condiciones; }
    public void setCondiciones(String v) { this.condiciones = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Boolean getAprobadaComite() { return aprobadaComite; }
    public void setAprobadaComite(Boolean v) { this.aprobadaComite = v; }
    public Contraparte getContraparte() { return contraparte; }
    public void setContraparte(Contraparte v) { this.contraparte = v; }
}
