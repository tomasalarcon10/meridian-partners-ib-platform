package co.meridian.plataforma.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class BanqueroDTO {
    private Long id;
    private Long version;
    private String nombre;
    private String foto;
    private String cargo;
    private String especialidad;
    private BigDecimal tarifaHora;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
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
