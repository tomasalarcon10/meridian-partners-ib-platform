package co.meridian.plataforma.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class AccesoDocumentoDTO {
    private Long id;
    private Long version;
    private String contraparte;
    private LocalDateTime fecha;
    private String accion;
    private Integer segundos;
    private String marcaAgua;
    private Long documentoId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getContraparte() { return contraparte; }
    public void setContraparte(String v) { this.contraparte = v; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime v) { this.fecha = v; }
    public String getAccion() { return accion; }
    public void setAccion(String v) { this.accion = v; }
    public Integer getSegundos() { return segundos; }
    public void setSegundos(Integer v) { this.segundos = v; }
    public String getMarcaAgua() { return marcaAgua; }
    public void setMarcaAgua(String v) { this.marcaAgua = v; }
    public Long getDocumentoId() { return documentoId; }
    public void setDocumentoId(Long v) { this.documentoId = v; }
}
