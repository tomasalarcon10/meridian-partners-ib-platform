package co.meridian.plataforma.service;

import co.meridian.plataforma.dto.RegistroHorasDTO;
import co.meridian.plataforma.exception.*;
import co.meridian.plataforma.model.RegistroHoras;
import co.meridian.plataforma.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class RegistroHorasService {
    private final RegistroHorasRepository repo;
    private final AsignacionRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public RegistroHorasService(RegistroHorasRepository repo, AsignacionRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<RegistroHorasDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<RegistroHorasDTO> findByParent(Long parentId) {
        return repo.findByAsignacionId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public RegistroHorasDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcRegistroHoras(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        RegistroHoras e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Fecha", e.getFecha());
        m.put("Horas", e.getHoras());
        m.put("Descripción", e.getDescripcion());
        m.putAll(rules.calcRegistroHoras(e));
        return m;
    }

    @Transactional
    public RegistroHorasDTO create(RegistroHorasDTO dto) {
        RegistroHoras e = new RegistroHoras();
        apply(dto, e);
        rules.onRegistroHoras(e, true);
        e = repo.save(e);
        audit.log("CREAR", "RegistroHoras", e.getId());
        return toDto(e);
    }

    @Transactional
    public RegistroHorasDTO update(Long id, RegistroHorasDTO dto) {
        RegistroHoras e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onRegistroHoras(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "RegistroHoras", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "RegistroHoras", id);
    }

    private RegistroHoras get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("RegistroHoras", id));
    }

    private void apply(RegistroHorasDTO dto, RegistroHoras e) {
        e.setFecha(dto.getFecha());
        e.setHoras(dto.getHoras());
        e.setDescripcion(dto.getDescripcion());
        if (dto.getAsignacionId() == null) throw new BusinessException("REQ", "Asignacion");
        e.setAsignacion(parentRepo.findById(dto.getAsignacionId()).orElseThrow(() -> new NotFoundException("Asignacion", dto.getAsignacionId())));
    }

    private RegistroHorasDTO toDto(RegistroHoras e) {
        RegistroHorasDTO d = mapper.map(e, RegistroHorasDTO.class);
        if (e.getAsignacion() != null) d.setAsignacionId(e.getAsignacion().getId());
        return d;
    }
}
