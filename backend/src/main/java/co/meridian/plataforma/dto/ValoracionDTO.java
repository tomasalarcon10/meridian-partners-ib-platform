package co.meridian.plataforma.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ValoracionDTO {
    private Long id;
    private Long version;
    private LocalDate fecha;
    private String metodologia;
    private Integer numeroVersion;
    private String analista;
    private BigDecimal ebitdaBase;
    private BigDecimal crecimiento;
    private BigDecimal wacc;
    private BigDecimal g;
    private BigDecimal multiplo;
    private Boolean publicada;
    private String revisadaPor;
    private Long mandatoId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public String getMetodologia() { return metodologia; }
    public void setMetodologia(String v) { this.metodologia = v; }
    public Integer getNumeroVersion() { return numeroVersion; }
    public void setNumeroVersion(Integer v) { this.numeroVersion = v; }
    public String getAnalista() { return analista; }
    public void setAnalista(String v) { this.analista = v; }
    public BigDecimal getEbitdaBase() { return ebitdaBase; }
    public void setEbitdaBase(BigDecimal v) { this.ebitdaBase = v; }
    public BigDecimal getCrecimiento() { return crecimiento; }
    public void setCrecimiento(BigDecimal v) { this.crecimiento = v; }
    public BigDecimal getWacc() { return wacc; }
    public void setWacc(BigDecimal v) { this.wacc = v; }
    public BigDecimal getG() { return g; }
    public void setG(BigDecimal v) { this.g = v; }
    public BigDecimal getMultiplo() { return multiplo; }
    public void setMultiplo(BigDecimal v) { this.multiplo = v; }
    public Boolean getPublicada() { return publicada; }
    public void setPublicada(Boolean v) { this.publicada = v; }
    public String getRevisadaPor() { return revisadaPor; }
    public void setRevisadaPor(String v) { this.revisadaPor = v; }
    public Long getMandatoId() { return mandatoId; }
    public void setMandatoId(Long v) { this.mandatoId = v; }
}
