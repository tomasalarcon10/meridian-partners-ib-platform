package co.meridian.plataforma.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class CarpetaDTO {
    private Long id;
    private Long version;
    private String nombre;
    private String icono;
    private String descripcion;
    private Long mandatoId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
    public String getIcono() { return icono; }
    public void setIcono(String v) { this.icono = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public Long getMandatoId() { return mandatoId; }
    public void setMandatoId(Long v) { this.mandatoId = v; }
}
