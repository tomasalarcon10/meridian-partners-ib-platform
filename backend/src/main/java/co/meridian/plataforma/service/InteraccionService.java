package co.meridian.plataforma.service;

import co.meridian.plataforma.dto.InteraccionDTO;
import co.meridian.plataforma.exception.*;
import co.meridian.plataforma.model.Interaccion;
import co.meridian.plataforma.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class InteraccionService {
    private final InteraccionRepository repo;
    private final ContraparteRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public InteraccionService(InteraccionRepository repo, ContraparteRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<InteraccionDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<InteraccionDTO> findByParent(Long parentId) {
        return repo.findByContraparteId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public InteraccionDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcInteraccion(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Interaccion e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Tipo", e.getTipo());
        m.put("Fecha", e.getFecha());
        m.put("Precio mínimo", e.getPrecioMin());
        m.put("Precio máximo", e.getPrecioMax());
        m.put("Condiciones", e.getCondiciones());
        m.put("Estado", e.getEstado());
        m.put("Aprobada por el comité", e.getAprobadaComite());
        m.putAll(rules.calcInteraccion(e));
        return m;
    }

    @Transactional
    public InteraccionDTO create(InteraccionDTO dto) {
        Interaccion e = new Interaccion();
        apply(dto, e);
        rules.onInteraccion(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Interaccion", e.getId());
        return toDto(e);
    }

    @Transactional
    public InteraccionDTO update(Long id, InteraccionDTO dto) {
        Interaccion e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onInteraccion(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Interaccion", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Interaccion", id);
    }

    private Interaccion get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Interaccion", id));
    }

    private void apply(InteraccionDTO dto, Interaccion e) {
        Opciones.validar("Tipo", dto.getTipo(), "teaser enviado", "NDA firmado", "IOI", "acceso al data room", "LOI");
        e.setTipo(dto.getTipo());
        e.setFecha(dto.getFecha());
        e.setPrecioMin(dto.getPrecioMin());
        e.setPrecioMax(dto.getPrecioMax());
        e.setCondiciones(dto.getCondiciones());
        Opciones.validar("Estado", dto.getEstado(), "vigente", "aceptada", "rechazada", "retirada");
        e.setEstado(dto.getEstado());
        e.setAprobadaComite(dto.getAprobadaComite());
        if (dto.getContraparteId() == null) throw new BusinessException("REQ", "Contraparte");
        e.setContraparte(parentRepo.findById(dto.getContraparteId()).orElseThrow(() -> new NotFoundException("Contraparte", dto.getContraparteId())));
    }

    private InteraccionDTO toDto(Interaccion e) {
        InteraccionDTO d = mapper.map(e, InteraccionDTO.class);
        if (e.getContraparte() != null) d.setContraparteId(e.getContraparte().getId());
        return d;
    }
}
