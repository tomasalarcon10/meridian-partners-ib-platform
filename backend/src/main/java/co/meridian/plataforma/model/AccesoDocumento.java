package co.meridian.plataforma.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class AccesoDocumento extends BaseEntity {
    private String contraparte;
    private LocalDateTime fecha;
    private String accion;
    private Integer segundos;
    private String marcaAgua;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "documento_id")
    private Documento documento;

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
    public Documento getDocumento() { return documento; }
    public void setDocumento(Documento v) { this.documento = v; }
}
