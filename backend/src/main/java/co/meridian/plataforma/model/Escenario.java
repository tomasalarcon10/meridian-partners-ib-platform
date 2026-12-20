package co.meridian.plataforma.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Escenario extends BaseEntity {
    private String nombre;
    @Column(precision = 19, scale = 4)
    private BigDecimal valorEmpresa;
    @Column(precision = 19, scale = 4)
    private BigDecimal valorPatrimonio;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "valoracion_id")
    private Valoracion valoracion;

    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
    public BigDecimal getValorEmpresa() { return valorEmpresa; }
    public void setValorEmpresa(BigDecimal v) { this.valorEmpresa = v; }
    public BigDecimal getValorPatrimonio() { return valorPatrimonio; }
    public void setValorPatrimonio(BigDecimal v) { this.valorPatrimonio = v; }
    public Valoracion getValoracion() { return valoracion; }
    public void setValoracion(Valoracion v) { this.valoracion = v; }
}
