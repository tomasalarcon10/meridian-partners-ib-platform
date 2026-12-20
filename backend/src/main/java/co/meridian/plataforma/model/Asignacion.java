package co.meridian.plataforma.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Asignacion extends BaseEntity {
    private String mandato;
    private String rol;
    private Integer horasPresupuestadas;
    private String estado;
    private Boolean alerta;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "banquero_id")
    private Banquero banquero;

    public String getMandato() { return mandato; }
    public void setMandato(String v) { this.mandato = v; }
    public String getRol() { return rol; }
    public void setRol(String v) { this.rol = v; }
    public Integer getHorasPresupuestadas() { return horasPresupuestadas; }
    public void setHorasPresupuestadas(Integer v) { this.horasPresupuestadas = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Boolean getAlerta() { return alerta; }
    public void setAlerta(Boolean v) { this.alerta = v; }
    public Banquero getBanquero() { return banquero; }
    public void setBanquero(Banquero v) { this.banquero = v; }
}
