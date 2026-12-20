package co.meridian.plataforma.service;

import co.meridian.plataforma.dto.BanqueroDTO;
import co.meridian.plataforma.exception.*;
import co.meridian.plataforma.model.Banquero;
import co.meridian.plataforma.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class BanqueroService {
    private final BanqueroRepository repo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public BanqueroService(BanqueroRepository repo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<BanqueroDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public BanqueroDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcBanquero(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Banquero e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Nombre", e.getNombre());
        m.put("Cargo", e.getCargo());
        m.put("Especialidad sectorial", e.getEspecialidad());
        m.put("Costo por hora", e.getTarifaHora());
        m.putAll(rules.calcBanquero(e));
        return m;
    }

    @Transactional
    public BanqueroDTO create(BanqueroDTO dto) {
        Banquero e = new Banquero();
        apply(dto, e);
        rules.onBanquero(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Banquero", e.getId());
        return toDto(e);
    }

    @Transactional
    public BanqueroDTO update(Long id, BanqueroDTO dto) {
        Banquero e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onBanquero(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Banquero", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Banquero", id);
    }

    private Banquero get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Banquero", id));
    }

    private void apply(BanqueroDTO dto, Banquero e) {
        e.setNombre(dto.getNombre());
        e.setFoto(dto.getFoto());
        Opciones.validar("Cargo", dto.getCargo(), "analista", "asociado", "VP", "director", "socio");
        e.setCargo(dto.getCargo());
        e.setEspecialidad(dto.getEspecialidad());
        e.setTarifaHora(dto.getTarifaHora());
    }

    private BanqueroDTO toDto(Banquero e) {
        BanqueroDTO d = mapper.map(e, BanqueroDTO.class);
        return d;
    }
}
