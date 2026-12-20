package co.meridian.plataforma.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Cliente extends BaseEntity {
    private String razonSocial;
    private String nit;
    private String logo;
    private String sector;
    private String pais;
    @Column(precision = 19, scale = 4)
    private BigDecimal ingresosAnuales;
    private String contacto;
    private Boolean coincidenciasResueltas;

    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String v) { this.razonSocial = v; }
    public String getNit() { return nit; }
    public void setNit(String v) { this.nit = v; }
    public String getLogo() { return logo; }
    public void setLogo(String v) { this.logo = v; }
    public String getSector() { return sector; }
    public void setSector(String v) { this.sector = v; }
    public String getPais() { return pais; }
    public void setPais(String v) { this.pais = v; }
    public BigDecimal getIngresosAnuales() { return ingresosAnuales; }
    public void setIngresosAnuales(BigDecimal v) { this.ingresosAnuales = v; }
    public String getContacto() { return contacto; }
    public void setContacto(String v) { this.contacto = v; }
    public Boolean getCoincidenciasResueltas() { return coincidenciasResueltas; }
    public void setCoincidenciasResueltas(Boolean v) { this.coincidenciasResueltas = v; }
}
