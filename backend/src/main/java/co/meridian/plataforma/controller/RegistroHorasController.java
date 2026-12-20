package co.meridian.plataforma.controller;

import co.meridian.plataforma.dto.RegistroHorasDTO;
import co.meridian.plataforma.service.RegistroHorasService;
import co.meridian.plataforma.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/registros-horas")
public class RegistroHorasController {
    private final RegistroHorasService service;
    private final PdfService pdf;

    public RegistroHorasController(RegistroHorasService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<RegistroHorasDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public RegistroHorasDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Registro de horas", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RegistroHorasDTO create(@RequestBody RegistroHorasDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public RegistroHorasDTO update(@PathVariable Long id, @RequestBody RegistroHorasDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
