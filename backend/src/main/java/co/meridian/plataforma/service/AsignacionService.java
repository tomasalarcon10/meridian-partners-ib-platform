package co.meridian.plataforma.service;

import co.meridian.plataforma.dto.AsignacionDTO;
import co.meridian.plataforma.exception.*;
import co.meridian.plataforma.model.Asignacion;
import co.meridian.plataforma.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class AsignacionService {
    private final AsignacionRepository repo;
    private final BanqueroRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public AsignacionService(AsignacionRepository repo, BanqueroRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<AsignacionDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<AsignacionDTO> findByParent(Long parentId) {
        return repo.findByBanqueroId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public AsignacionDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcAsignacion(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Asignacion e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Mandato (nombre clave)", e.getMandato());
        m.put("Rol", e.getRol());
        m.put("Horas presupuestadas", e.getHorasPresupuestadas());
        m.put("Estado", e.getEstado());
        m.put("Alerta al socio", e.getAlerta());
        m.putAll(rules.calcAsignacion(e));
        return m;
    }

    @Transactional
    public AsignacionDTO create(AsignacionDTO dto) {
        Asignacion e = new Asignacion();
        apply(dto, e);
        rules.onAsignacion(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Asignacion", e.getId());
        return toDto(e);
    }

    @Transactional
    public AsignacionDTO update(Long id, AsignacionDTO dto) {
        Asignacion e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onAsignacion(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Asignacion", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Asignacion", id);
    }

    private Asignacion get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Asignacion", id));
    }

    private void apply(AsignacionDTO dto, Asignacion e) {
        e.setMandato(dto.getMandato());
        e.setRol(dto.getRol());
        e.setHorasPresupuestadas(dto.getHorasPresupuestadas());
        Opciones.validar("Estado", dto.getEstado(), "activa", "cerrada");
        e.setEstado(dto.getEstado());
        e.setAlerta(dto.getAlerta());
        if (dto.getBanqueroId() == null) throw new BusinessException("REQ", "Banquero");
        e.setBanquero(parentRepo.findById(dto.getBanqueroId()).orElseThrow(() -> new NotFoundException("Banquero", dto.getBanqueroId())));
    }

    private AsignacionDTO toDto(Asignacion e) {
        AsignacionDTO d = mapper.map(e, AsignacionDTO.class);
        if (e.getBanquero() != null) d.setBanqueroId(e.getBanquero().getId());
        return d;
    }
}
