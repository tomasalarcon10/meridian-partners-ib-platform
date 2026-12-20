package co.meridian.plataforma.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class AsignacionDTO {
    private Long id;
    private Long version;
    private String mandato;
    private String rol;
    private Integer horasPresupuestadas;
    private String estado;
    private Boolean alerta;
    private Long banqueroId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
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
    public Long getBanqueroId() { return banqueroId; }
    public void setBanqueroId(Long v) { this.banqueroId = v; }
}
