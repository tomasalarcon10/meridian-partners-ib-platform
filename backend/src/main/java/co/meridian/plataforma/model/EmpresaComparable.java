package co.meridian.plataforma.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class EmpresaComparable extends BaseEntity {
    private String empresa;
    private String ticker;
    private String logo;
    @Column(precision = 19, scale = 4)
    private BigDecimal evEbitda;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "valoracion_id")
    private Valoracion valoracion;

    public String getEmpresa() { return empresa; }
    public void setEmpresa(String v) { this.empresa = v; }
    public String getTicker() { return ticker; }
    public void setTicker(String v) { this.ticker = v; }
    public String getLogo() { return logo; }
    public void setLogo(String v) { this.logo = v; }
    public BigDecimal getEvEbitda() { return evEbitda; }
    public void setEvEbitda(BigDecimal v) { this.evEbitda = v; }
    public Valoracion getValoracion() { return valoracion; }
    public void setValoracion(Valoracion v) { this.valoracion = v; }
}
