package co.meridian.plataforma.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class EscenarioDTO {
    private Long id;
    private Long version;
    private String nombre;
    private BigDecimal valorEmpresa;
    private BigDecimal valorPatrimonio;
    private Long valoracionId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
    public BigDecimal getValorEmpresa() { return valorEmpresa; }
    public void setValorEmpresa(BigDecimal v) { this.valorEmpresa = v; }
    public BigDecimal getValorPatrimonio() { return valorPatrimonio; }
    public void setValorPatrimonio(BigDecimal v) { this.valorPatrimonio = v; }
    public Long getValoracionId() { return valoracionId; }
    public void setValoracionId(Long v) { this.valoracionId = v; }
}
