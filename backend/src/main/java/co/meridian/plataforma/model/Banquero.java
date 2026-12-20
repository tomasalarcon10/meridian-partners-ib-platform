package co.meridian.plataforma.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Banquero extends BaseEntity {
    private String nombre;
    private String foto;
    private String cargo;
    private String especialidad;
    @Column(precision = 19, scale = 4)
    private BigDecimal tarifaHora;

    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
    public String getFoto() { return foto; }
    public void setFoto(String v) { this.foto = v; }
    public String getCargo() { return cargo; }
    public void setCargo(String v) { this.cargo = v; }
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String v) { this.especialidad = v; }
    public BigDecimal getTarifaHora() { return tarifaHora; }
    public void setTarifaHora(BigDecimal v) { this.tarifaHora = v; }
}
