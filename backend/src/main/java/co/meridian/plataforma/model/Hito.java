package co.meridian.plataforma.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Hito extends BaseEntity {
    private String nombre;
    private LocalDate fechaObjetivo;
    private LocalDate fechaReal;
    private String responsable;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mandato_id")
    private Mandato mandato;

    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
    public LocalDate getFechaObjetivo() { return fechaObjetivo; }
    public void setFechaObjetivo(LocalDate v) { this.fechaObjetivo = v; }
    public LocalDate getFechaReal() { return fechaReal; }
    public void setFechaReal(LocalDate v) { this.fechaReal = v; }
    public String getResponsable() { return responsable; }
    public void setResponsable(String v) { this.responsable = v; }
    public Mandato getMandato() { return mandato; }
    public void setMandato(Mandato v) { this.mandato = v; }
}
