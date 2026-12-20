package co.meridian.plataforma.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class RegistroHorasDTO {
    private Long id;
    private Long version;
    private LocalDate fecha;
    private BigDecimal horas;
    private String descripcion;
    private Long asignacionId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public BigDecimal getHoras() { return horas; }
    public void setHoras(BigDecimal v) { this.horas = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public Long getAsignacionId() { return asignacionId; }
    public void setAsignacionId(Long v) { this.asignacionId = v; }
}
