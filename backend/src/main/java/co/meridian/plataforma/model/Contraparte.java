package co.meridian.plataforma.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Contraparte extends BaseEntity {
    private String nombre;
    private String logo;
    private String tipo;
    private String pais;
    private String prioridad;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mandato_id")
    private Mandato mandato;

    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
    public String getLogo() { return logo; }
    public void setLogo(String v) { this.logo = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public String getPais() { return pais; }
    public void setPais(String v) { this.pais = v; }
    public String getPrioridad() { return prioridad; }
    public void setPrioridad(String v) { this.prioridad = v; }
    public Mandato getMandato() { return mandato; }
    public void setMandato(Mandato v) { this.mandato = v; }
}
