package co.meridian.plataforma.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class RegistroHoras extends BaseEntity {
    private LocalDate fecha;
    @Column(precision = 19, scale = 4)
    private BigDecimal horas;
    private String descripcion;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "asignacion_id")
    private Asignacion asignacion;

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public BigDecimal getHoras() { return horas; }
    public void setHoras(BigDecimal v) { this.horas = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public Asignacion getAsignacion() { return asignacion; }
    public void setAsignacion(Asignacion v) { this.asignacion = v; }
}
