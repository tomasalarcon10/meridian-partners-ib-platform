package co.meridian.plataforma.service;

import co.meridian.plataforma.dto.ClienteDTO;
import co.meridian.plataforma.exception.*;
import co.meridian.plataforma.model.Cliente;
import co.meridian.plataforma.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ClienteService {
    private final ClienteRepository repo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public ClienteService(ClienteRepository repo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ClienteDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public ClienteDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcCliente(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Cliente e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Razón social", e.getRazonSocial());
        m.put("NIT", e.getNit());
        m.put("Sector", e.getSector());
        m.put("País", e.getPais());
        m.put("Ingresos anuales aproximados", e.getIngresosAnuales());
        m.put("Contacto principal", e.getContacto());
        m.put("Coincidencias SARLAFT resueltas", e.getCoincidenciasResueltas());
        m.putAll(rules.calcCliente(e));
        return m;
    }

    @Transactional
    public ClienteDTO create(ClienteDTO dto) {
        Cliente e = new Cliente();
        apply(dto, e);
        rules.onCliente(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Cliente", e.getId());
        return toDto(e);
    }

    @Transactional
    public ClienteDTO update(Long id, ClienteDTO dto) {
        Cliente e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onCliente(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Cliente", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Cliente", id);
    }

    private Cliente get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Cliente", id));
    }

    private void apply(ClienteDTO dto, Cliente e) {
        e.setRazonSocial(dto.getRazonSocial());
        e.setNit(dto.getNit());
        e.setLogo(dto.getLogo());
        e.setSector(dto.getSector());
        Opciones.validar("País", dto.getPais(), "Colombia", "M\u00e9xico", "Per\u00fa", "Chile");
        e.setPais(dto.getPais());
        e.setIngresosAnuales(dto.getIngresosAnuales());
        e.setContacto(dto.getContacto());
        e.setCoincidenciasResueltas(dto.getCoincidenciasResueltas());
    }

    private ClienteDTO toDto(Cliente e) {
        ClienteDTO d = mapper.map(e, ClienteDTO.class);
        return d;
    }
}
