package co.meridian.plataforma.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class InteraccionDTO {
    private Long id;
    private Long version;
    private String tipo;
    private LocalDate fecha;
    private BigDecimal precioMin;
    private BigDecimal precioMax;
    private String condiciones;
    private String estado;
    private Boolean aprobadaComite;
    private Long contraparteId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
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
    public Long getContraparteId() { return contraparteId; }
    public void setContraparteId(Long v) { this.contraparteId = v; }
}
