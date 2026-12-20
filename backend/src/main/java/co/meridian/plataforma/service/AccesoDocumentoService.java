package co.meridian.plataforma.service;

import co.meridian.plataforma.dto.AccesoDocumentoDTO;
import co.meridian.plataforma.exception.*;
import co.meridian.plataforma.model.AccesoDocumento;
import co.meridian.plataforma.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class AccesoDocumentoService {
    private final AccesoDocumentoRepository repo;
    private final DocumentoRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public AccesoDocumentoService(AccesoDocumentoRepository repo, DocumentoRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<AccesoDocumentoDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<AccesoDocumentoDTO> findByParent(Long parentId) {
        return repo.findByDocumentoId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public AccesoDocumentoDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcAccesoDocumento(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        AccesoDocumento e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Contraparte", e.getContraparte());
        m.put("Fecha y hora", e.getFecha());
        m.put("Acción", e.getAccion());
        m.put("Tiempo (segundos)", e.getSegundos());
        m.put("Marca de agua", e.getMarcaAgua());
        m.putAll(rules.calcAccesoDocumento(e));
        return m;
    }

    @Transactional
    public AccesoDocumentoDTO create(AccesoDocumentoDTO dto) {
        AccesoDocumento e = new AccesoDocumento();
        apply(dto, e);
        rules.onAccesoDocumento(e, true);
        e = repo.save(e);
        audit.log("CREAR", "AccesoDocumento", e.getId());
        return toDto(e);
    }

    @Transactional
    public AccesoDocumentoDTO update(Long id, AccesoDocumentoDTO dto) {
        AccesoDocumento e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onAccesoDocumento(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "AccesoDocumento", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "AccesoDocumento", id);
    }

    private AccesoDocumento get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("AccesoDocumento", id));
    }

    private void apply(AccesoDocumentoDTO dto, AccesoDocumento e) {
        e.setContraparte(dto.getContraparte());
        e.setFecha(dto.getFecha());
        Opciones.validar("Acción", dto.getAccion(), "apertura", "descarga");
        e.setAccion(dto.getAccion());
        e.setSegundos(dto.getSegundos());
        e.setMarcaAgua(dto.getMarcaAgua());
        if (dto.getDocumentoId() == null) throw new BusinessException("REQ", "Documento");
        e.setDocumento(parentRepo.findById(dto.getDocumentoId()).orElseThrow(() -> new NotFoundException("Documento", dto.getDocumentoId())));
    }

    private AccesoDocumentoDTO toDto(AccesoDocumento e) {
        AccesoDocumentoDTO d = mapper.map(e, AccesoDocumentoDTO.class);
        if (e.getDocumento() != null) d.setDocumentoId(e.getDocumento().getId());
        return d;
    }
}
