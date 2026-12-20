package co.meridian.plataforma.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class DocumentoDTO {
    private Long id;
    private Long version;
    private String nombre;
    private Integer numeroVersion;
    private String url;
    private LocalDate fecha;
    private String nivel;
    private Long carpetaId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
    public Integer getNumeroVersion() { return numeroVersion; }
    public void setNumeroVersion(Integer v) { this.numeroVersion = v; }
    public String getUrl() { return url; }
    public void setUrl(String v) { this.url = v; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public String getNivel() { return nivel; }
    public void setNivel(String v) { this.nivel = v; }
    public Long getCarpetaId() { return carpetaId; }
    public void setCarpetaId(Long v) { this.carpetaId = v; }
}
