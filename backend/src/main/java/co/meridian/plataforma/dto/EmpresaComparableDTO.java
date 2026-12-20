package co.meridian.plataforma.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class EmpresaComparableDTO {
    private Long id;
    private Long version;
    private String empresa;
    private String ticker;
    private String logo;
    private BigDecimal evEbitda;
    private Long valoracionId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getEmpresa() { return empresa; }
    public void setEmpresa(String v) { this.empresa = v; }
    public String getTicker() { return ticker; }
    public void setTicker(String v) { this.ticker = v; }
    public String getLogo() { return logo; }
    public void setLogo(String v) { this.logo = v; }
    public BigDecimal getEvEbitda() { return evEbitda; }
    public void setEvEbitda(BigDecimal v) { this.evEbitda = v; }
    public Long getValoracionId() { return valoracionId; }
    public void setValoracionId(Long v) { this.valoracionId = v; }
}
