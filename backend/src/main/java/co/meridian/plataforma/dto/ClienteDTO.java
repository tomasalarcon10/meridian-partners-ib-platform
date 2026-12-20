package co.meridian.plataforma.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ClienteDTO {
    private Long id;
    private Long version;
    private String razonSocial;
    private String nit;
    private String logo;
    private String sector;
    private String pais;
    private BigDecimal ingresosAnuales;
    private String contacto;
    private Boolean coincidenciasResueltas;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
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
