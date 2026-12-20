package co.meridian.plataforma.service;

import co.meridian.plataforma.dto.CarpetaDTO;
import co.meridian.plataforma.exception.*;
import co.meridian.plataforma.model.Carpeta;
import co.meridian.plataforma.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CarpetaService {
    private final CarpetaRepository repo;
    private final MandatoRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public CarpetaService(CarpetaRepository repo, MandatoRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<CarpetaDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<CarpetaDTO> findByParent(Long parentId) {
        return repo.findByMandatoId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public CarpetaDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcCarpeta(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Carpeta e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Carpeta", e.getNombre());
        m.put("Descripción", e.getDescripcion());
        m.putAll(rules.calcCarpeta(e));
        return m;
    }

    @Transactional
    public CarpetaDTO create(CarpetaDTO dto) {
        Carpeta e = new Carpeta();
        apply(dto, e);
        rules.onCarpeta(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Carpeta", e.getId());
        return toDto(e);
    }

    @Transactional
    public CarpetaDTO update(Long id, CarpetaDTO dto) {
        Carpeta e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onCarpeta(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Carpeta", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Carpeta", id);
    }

    private Carpeta get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Carpeta", id));
    }

    private void apply(CarpetaDTO dto, Carpeta e) {
        Opciones.validar("Carpeta", dto.getNombre(), "finanzas", "legal", "comercial", "RR. HH.");
        e.setNombre(dto.getNombre());
        e.setIcono(dto.getIcono());
        e.setDescripcion(dto.getDescripcion());
        if (dto.getMandatoId() == null) throw new BusinessException("REQ", "Mandato");
        e.setMandato(parentRepo.findById(dto.getMandatoId()).orElseThrow(() -> new NotFoundException("Mandato", dto.getMandatoId())));
    }

    private CarpetaDTO toDto(Carpeta e) {
        CarpetaDTO d = mapper.map(e, CarpetaDTO.class);
        if (e.getMandato() != null) d.setMandatoId(e.getMandato().getId());
        return d;
    }
}
