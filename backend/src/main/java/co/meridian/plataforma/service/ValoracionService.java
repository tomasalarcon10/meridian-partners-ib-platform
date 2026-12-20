package co.meridian.plataforma.service;

import co.meridian.plataforma.dto.ValoracionDTO;
import co.meridian.plataforma.exception.*;
import co.meridian.plataforma.model.Valoracion;
import co.meridian.plataforma.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ValoracionService {
    private final ValoracionRepository repo;
    private final MandatoRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public ValoracionService(ValoracionRepository repo, MandatoRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ValoracionDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<ValoracionDTO> findByParent(Long parentId) {
        return repo.findByMandatoId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public ValoracionDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcValoracion(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Valoracion e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Fecha", e.getFecha());
        m.put("Metodología", e.getMetodologia());
        m.put("Versión", e.getNumeroVersion());
        m.put("Analista", e.getAnalista());
        m.put("EBITDA base", e.getEbitdaBase());
        m.put("Crecimiento", e.getCrecimiento());
        m.put("WACC", e.getWacc());
        m.put("Crecimiento a perpetuidad (g)", e.getG());
        m.put("Múltiplo EV/EBITDA", e.getMultiplo());
        m.put("Publicada al cliente", e.getPublicada());
        m.put("Revisada por", e.getRevisadaPor());
        m.putAll(rules.calcValoracion(e));
        return m;
    }

    @Transactional
    public ValoracionDTO create(ValoracionDTO dto) {
        Valoracion e = new Valoracion();
        apply(dto, e);
        rules.onValoracion(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Valoracion", e.getId());
        return toDto(e);
    }

    @Transactional
    public ValoracionDTO update(Long id, ValoracionDTO dto) {
        Valoracion e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onValoracion(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Valoracion", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Valoracion", id);
    }

    private Valoracion get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Valoracion", id));
    }

    private void apply(ValoracionDTO dto, Valoracion e) {
        e.setFecha(dto.getFecha());
        Opciones.validar("Metodología", dto.getMetodologia(), "DCF", "comparables", "transacciones precedentes", "LBO");
        e.setMetodologia(dto.getMetodologia());
        e.setNumeroVersion(dto.getNumeroVersion());
        e.setAnalista(dto.getAnalista());
        e.setEbitdaBase(dto.getEbitdaBase());
        e.setCrecimiento(dto.getCrecimiento());
        e.setWacc(dto.getWacc());
        e.setG(dto.getG());
        e.setMultiplo(dto.getMultiplo());
        e.setPublicada(dto.getPublicada());
        e.setRevisadaPor(dto.getRevisadaPor());
        if (dto.getMandatoId() == null) throw new BusinessException("REQ", "Mandato");
        e.setMandato(parentRepo.findById(dto.getMandatoId()).orElseThrow(() -> new NotFoundException("Mandato", dto.getMandatoId())));
    }

    private ValoracionDTO toDto(Valoracion e) {
        ValoracionDTO d = mapper.map(e, ValoracionDTO.class);
        if (e.getMandato() != null) d.setMandatoId(e.getMandato().getId());
        return d;
    }
}
