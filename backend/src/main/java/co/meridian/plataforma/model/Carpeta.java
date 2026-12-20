package co.meridian.plataforma.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Carpeta extends BaseEntity {
    private String nombre;
    private String icono;
    private String descripcion;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mandato_id")
    private Mandato mandato;

    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
    public String getIcono() { return icono; }
    public void setIcono(String v) { this.icono = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public Mandato getMandato() { return mandato; }
    public void setMandato(Mandato v) { this.mandato = v; }
}
