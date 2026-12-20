package co.meridian.plataforma.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class RegistroAuditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String accion;
    private String entidad;
    private Long entidadId;
    private LocalDateTime fecha;

    public RegistroAuditoria() { }

    public RegistroAuditoria(String accion, String entidad, Long entidadId) {
        this.accion = accion;
        this.entidad = entidad;
        this.entidadId = entidadId;
        this.fecha = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getAccion() { return accion; }
    public String getEntidad() { return entidad; }
    public Long getEntidadId() { return entidadId; }
    public LocalDateTime getFecha() { return fecha; }
}
