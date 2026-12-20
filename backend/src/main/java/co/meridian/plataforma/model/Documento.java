package co.meridian.plataforma.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Documento extends BaseEntity {
    private String nombre;
    private Integer numeroVersion;
    private String url;
    private LocalDate fecha;
    private String nivel;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "carpeta_id")
    private Carpeta carpeta;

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
    public Carpeta getCarpeta() { return carpeta; }
    public void setCarpeta(Carpeta v) { this.carpeta = v; }
}
