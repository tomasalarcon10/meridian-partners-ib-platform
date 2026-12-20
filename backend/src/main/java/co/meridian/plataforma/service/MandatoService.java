package co.meridian.plataforma.service;

import co.meridian.plataforma.dto.MandatoDTO;
import co.meridian.plataforma.exception.*;
import co.meridian.plataforma.model.Mandato;
import co.meridian.plataforma.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class MandatoService {
    private final MandatoRepository repo;
    private final ClienteRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public MandatoService(MandatoRepository repo, ClienteRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<MandatoDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<MandatoDTO> findByParent(Long parentId) {
        return repo.findByClienteId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public MandatoDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcMandato(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Mandato e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Nombre clave", e.getNombreClave());
        m.put("Tipo", e.getTipo());
        m.put("Fecha de firma", e.getFechaFirma());
        m.put("Valor de empresa esperado", e.getValorEmpresaEsperado());
        m.put("Honorario fijo mensual (retainer)", e.getRetainerMensual());
        m.put("Honorario de éxito (%)", e.getPorcentajeExito());
        m.put("Estado", e.getEstado());
        m.putAll(rules.calcMandato(e));
        return m;
    }

    @Transactional
    public MandatoDTO create(MandatoDTO dto) {
        Mandato e = new Mandato();
        apply(dto, e);
        rules.onMandato(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Mandato", e.getId());
        return toDto(e);
    }

    @Transactional
    public MandatoDTO update(Long id, MandatoDTO dto) {
        Mandato e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onMandato(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Mandato", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Mandato", id);
    }

    private Mandato get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Mandato", id));
    }

    private void apply(MandatoDTO dto, Mandato e) {
        e.setNombreClave(dto.getNombreClave());
        Opciones.validar("Tipo", dto.getTipo(), "sell-side", "buy-side", "levantamiento de capital", "consultor\u00eda");
        e.setTipo(dto.getTipo());
        e.setFechaFirma(dto.getFechaFirma());
        e.setValorEmpresaEsperado(dto.getValorEmpresaEsperado());
        e.setRetainerMensual(dto.getRetainerMensual());
        e.setPorcentajeExito(dto.getPorcentajeExito());
        Opciones.validar("Estado", dto.getEstado(), "firmado", "pitch", "en mercado", "en negociaci\u00f3n", "cerrado", "ca\u00eddo");
        e.setEstado(dto.getEstado());
        if (dto.getClienteId() == null) throw new BusinessException("REQ", "Cliente");
        e.setCliente(parentRepo.findById(dto.getClienteId()).orElseThrow(() -> new NotFoundException("Cliente", dto.getClienteId())));
    }

    private MandatoDTO toDto(Mandato e) {
        MandatoDTO d = mapper.map(e, MandatoDTO.class);
        if (e.getCliente() != null) d.setClienteId(e.getCliente().getId());
        return d;
    }
}
