package co.meridian.plataforma.service;

import co.meridian.plataforma.dto.EscenarioDTO;
import co.meridian.plataforma.exception.*;
import co.meridian.plataforma.model.Escenario;
import co.meridian.plataforma.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class EscenarioService {
    private final EscenarioRepository repo;
    private final ValoracionRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public EscenarioService(EscenarioRepository repo, ValoracionRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<EscenarioDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<EscenarioDTO> findByParent(Long parentId) {
        return repo.findByValoracionId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public EscenarioDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcEscenario(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Escenario e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Escenario", e.getNombre());
        m.put("Valor de empresa", e.getValorEmpresa());
        m.put("Valor del patrimonio", e.getValorPatrimonio());
        m.putAll(rules.calcEscenario(e));
        return m;
    }

    @Transactional
    public EscenarioDTO create(EscenarioDTO dto) {
        Escenario e = new Escenario();
        apply(dto, e);
        rules.onEscenario(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Escenario", e.getId());
        return toDto(e);
    }

    @Transactional
    public EscenarioDTO update(Long id, EscenarioDTO dto) {
        Escenario e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onEscenario(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Escenario", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Escenario", id);
    }

    private Escenario get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Escenario", id));
    }

    private void apply(EscenarioDTO dto, Escenario e) {
        Opciones.validar("Escenario", dto.getNombre(), "base", "pesimista", "optimista");
        e.setNombre(dto.getNombre());
        e.setValorEmpresa(dto.getValorEmpresa());
        e.setValorPatrimonio(dto.getValorPatrimonio());
        if (dto.getValoracionId() == null) throw new BusinessException("REQ", "Valoracion");
        e.setValoracion(parentRepo.findById(dto.getValoracionId()).orElseThrow(() -> new NotFoundException("Valoracion", dto.getValoracionId())));
    }

    private EscenarioDTO toDto(Escenario e) {
        EscenarioDTO d = mapper.map(e, EscenarioDTO.class);
        if (e.getValoracion() != null) d.setValoracionId(e.getValoracion().getId());
        return d;
    }
}
