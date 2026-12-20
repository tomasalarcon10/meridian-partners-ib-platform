package co.meridian.plataforma.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class HitoDTO {
    private Long id;
    private Long version;
    private String nombre;
    private LocalDate fechaObjetivo;
    private LocalDate fechaReal;
    private String responsable;
    private Long mandatoId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
    public LocalDate getFechaObjetivo() { return fechaObjetivo; }
    public void setFechaObjetivo(LocalDate v) { this.fechaObjetivo = v; }
    public LocalDate getFechaReal() { return fechaReal; }
    public void setFechaReal(LocalDate v) { this.fechaReal = v; }
    public String getResponsable() { return responsable; }
    public void setResponsable(String v) { this.responsable = v; }
    public Long getMandatoId() { return mandatoId; }
    public void setMandatoId(Long v) { this.mandatoId = v; }
}
