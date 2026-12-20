package co.meridian.plataforma.service;

import co.meridian.plataforma.dto.ContraparteDTO;
import co.meridian.plataforma.exception.*;
import co.meridian.plataforma.model.Contraparte;
import co.meridian.plataforma.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ContraparteService {
    private final ContraparteRepository repo;
    private final MandatoRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public ContraparteService(ContraparteRepository repo, MandatoRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ContraparteDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<ContraparteDTO> findByParent(Long parentId) {
        return repo.findByMandatoId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public ContraparteDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcContraparte(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Contraparte e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Nombre", e.getNombre());
        m.put("Tipo", e.getTipo());
        m.put("País", e.getPais());
        m.put("Prioridad", e.getPrioridad());
        m.putAll(rules.calcContraparte(e));
        return m;
    }

    @Transactional
    public ContraparteDTO create(ContraparteDTO dto) {
        Contraparte e = new Contraparte();
        apply(dto, e);
        rules.onContraparte(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Contraparte", e.getId());
        return toDto(e);
    }

    @Transactional
    public ContraparteDTO update(Long id, ContraparteDTO dto) {
        Contraparte e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onContraparte(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Contraparte", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Contraparte", id);
    }

    private Contraparte get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Contraparte", id));
    }

    private void apply(ContraparteDTO dto, Contraparte e) {
        e.setNombre(dto.getNombre());
        e.setLogo(dto.getLogo());
        Opciones.validar("Tipo", dto.getTipo(), "estrat\u00e9gico", "fondo de capital privado");
        e.setTipo(dto.getTipo());
        Opciones.validar("País", dto.getPais(), "Colombia", "M\u00e9xico", "Per\u00fa", "Chile", "Estados Unidos", "Espa\u00f1a");
        e.setPais(dto.getPais());
        Opciones.validar("Prioridad", dto.getPrioridad(), "alta", "media", "baja");
        e.setPrioridad(dto.getPrioridad());
        if (dto.getMandatoId() == null) throw new BusinessException("REQ", "Mandato");
        e.setMandato(parentRepo.findById(dto.getMandatoId()).orElseThrow(() -> new NotFoundException("Mandato", dto.getMandatoId())));
    }

    private ContraparteDTO toDto(Contraparte e) {
        ContraparteDTO d = mapper.map(e, ContraparteDTO.class);
        if (e.getMandato() != null) d.setMandatoId(e.getMandato().getId());
        return d;
    }
}
