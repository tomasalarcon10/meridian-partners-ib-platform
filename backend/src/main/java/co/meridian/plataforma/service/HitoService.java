package co.meridian.plataforma.service;

import co.meridian.plataforma.dto.HitoDTO;
import co.meridian.plataforma.exception.*;
import co.meridian.plataforma.model.Hito;
import co.meridian.plataforma.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class HitoService {
    private final HitoRepository repo;
    private final MandatoRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public HitoService(HitoRepository repo, MandatoRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<HitoDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<HitoDTO> findByParent(Long parentId) {
        return repo.findByMandatoId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public HitoDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcHito(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Hito e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Nombre", e.getNombre());
        m.put("Fecha objetivo", e.getFechaObjetivo());
        m.put("Fecha real", e.getFechaReal());
        m.put("Responsable", e.getResponsable());
        m.putAll(rules.calcHito(e));
        return m;
    }

    @Transactional
    public HitoDTO create(HitoDTO dto) {
        Hito e = new Hito();
        apply(dto, e);
        rules.onHito(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Hito", e.getId());
        return toDto(e);
    }

    @Transactional
    public HitoDTO update(Long id, HitoDTO dto) {
        Hito e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onHito(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Hito", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Hito", id);
    }

    private Hito get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Hito", id));
    }

    private void apply(HitoDTO dto, Hito e) {
        e.setNombre(dto.getNombre());
        e.setFechaObjetivo(dto.getFechaObjetivo());
        e.setFechaReal(dto.getFechaReal());
        e.setResponsable(dto.getResponsable());
        if (dto.getMandatoId() == null) throw new BusinessException("REQ", "Mandato");
        e.setMandato(parentRepo.findById(dto.getMandatoId()).orElseThrow(() -> new NotFoundException("Mandato", dto.getMandatoId())));
    }

    private HitoDTO toDto(Hito e) {
        HitoDTO d = mapper.map(e, HitoDTO.class);
        if (e.getMandato() != null) d.setMandatoId(e.getMandato().getId());
        return d;
    }
}
