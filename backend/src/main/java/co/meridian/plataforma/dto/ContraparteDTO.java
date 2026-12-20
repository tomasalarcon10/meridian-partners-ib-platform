package co.meridian.plataforma.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ContraparteDTO {
    private Long id;
    private Long version;
    private String nombre;
    private String logo;
    private String tipo;
    private String pais;
    private String prioridad;
    private Long mandatoId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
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
    public Long getMandatoId() { return mandatoId; }
    public void setMandatoId(Long v) { this.mandatoId = v; }
}
