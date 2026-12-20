package co.meridian.plataforma.service;

import co.meridian.plataforma.dto.DocumentoDTO;
import co.meridian.plataforma.exception.*;
import co.meridian.plataforma.model.Documento;
import co.meridian.plataforma.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class DocumentoService {
    private final DocumentoRepository repo;
    private final CarpetaRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public DocumentoService(DocumentoRepository repo, CarpetaRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<DocumentoDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<DocumentoDTO> findByParent(Long parentId) {
        return repo.findByCarpetaId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public DocumentoDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcDocumento(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Documento e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Nombre", e.getNombre());
        m.put("Versión", e.getNumeroVersion());
        m.put("URL", e.getUrl());
        m.put("Fecha", e.getFecha());
        m.put("Nivel", e.getNivel());
        m.putAll(rules.calcDocumento(e));
        return m;
    }

    @Transactional
    public DocumentoDTO create(DocumentoDTO dto) {
        Documento e = new Documento();
        apply(dto, e);
        rules.onDocumento(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Documento", e.getId());
        return toDto(e);
    }

    @Transactional
    public DocumentoDTO update(Long id, DocumentoDTO dto) {
        Documento e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onDocumento(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Documento", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Documento", id);
    }

    private Documento get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Documento", id));
    }

    private void apply(DocumentoDTO dto, Documento e) {
        e.setNombre(dto.getNombre());
        e.setNumeroVersion(dto.getNumeroVersion());
        e.setUrl(dto.getUrl());
        e.setFecha(dto.getFecha());
        Opciones.validar("Nivel", dto.getNivel(), "general", "restringido");
        e.setNivel(dto.getNivel());
        if (dto.getCarpetaId() == null) throw new BusinessException("REQ", "Carpeta");
        e.setCarpeta(parentRepo.findById(dto.getCarpetaId()).orElseThrow(() -> new NotFoundException("Carpeta", dto.getCarpetaId())));
    }

    private DocumentoDTO toDto(Documento e) {
        DocumentoDTO d = mapper.map(e, DocumentoDTO.class);
        if (e.getCarpeta() != null) d.setCarpetaId(e.getCarpeta().getId());
        return d;
    }
}
