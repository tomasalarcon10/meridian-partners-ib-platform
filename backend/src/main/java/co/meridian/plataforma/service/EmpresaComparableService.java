package co.meridian.plataforma.service;

import co.meridian.plataforma.dto.EmpresaComparableDTO;
import co.meridian.plataforma.exception.*;
import co.meridian.plataforma.model.EmpresaComparable;
import co.meridian.plataforma.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpresaComparableService {
    private final EmpresaComparableRepository repo;
    private final ValoracionRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public EmpresaComparableService(EmpresaComparableRepository repo, ValoracionRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<EmpresaComparableDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<EmpresaComparableDTO> findByParent(Long parentId) {
        return repo.findByValoracionId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public EmpresaComparableDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcEmpresaComparable(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        EmpresaComparable e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Empresa (universo de 85)", e.getEmpresa());
        m.put("Ticker", e.getTicker());
        m.put("EV/EBITDA", e.getEvEbitda());
        m.putAll(rules.calcEmpresaComparable(e));
        return m;
    }

    @Transactional
    public EmpresaComparableDTO create(EmpresaComparableDTO dto) {
        EmpresaComparable e = new EmpresaComparable();
        apply(dto, e);
        rules.onEmpresaComparable(e, true);
        e = repo.save(e);
        audit.log("CREAR", "EmpresaComparable", e.getId());
        return toDto(e);
    }

    @Transactional
    public EmpresaComparableDTO update(Long id, EmpresaComparableDTO dto) {
        EmpresaComparable e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onEmpresaComparable(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "EmpresaComparable", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "EmpresaComparable", id);
    }

    private EmpresaComparable get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("EmpresaComparable", id));
    }

    private void apply(EmpresaComparableDTO dto, EmpresaComparable e) {
        e.setEmpresa(dto.getEmpresa());
        e.setTicker(dto.getTicker());
        e.setLogo(dto.getLogo());
        e.setEvEbitda(dto.getEvEbitda());
        if (dto.getValoracionId() == null) throw new BusinessException("REQ", "Valoracion");
        e.setValoracion(parentRepo.findById(dto.getValoracionId()).orElseThrow(() -> new NotFoundException("Valoracion", dto.getValoracionId())));
    }

    private EmpresaComparableDTO toDto(EmpresaComparable e) {
        EmpresaComparableDTO d = mapper.map(e, EmpresaComparableDTO.class);
        if (e.getValoracion() != null) d.setValoracionId(e.getValoracion().getId());
        return d;
    }
}
