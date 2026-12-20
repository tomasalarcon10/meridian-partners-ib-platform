package co.meridian.plataforma.controller;

import co.meridian.plataforma.dto.ContraparteDTO;
import co.meridian.plataforma.service.ContraparteService;
import co.meridian.plataforma.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/contrapartes")
public class ContraparteController {
    private final ContraparteService service;
    private final PdfService pdf;

    public ContraparteController(ContraparteService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<ContraparteDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public ContraparteDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Contraparte", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContraparteDTO create(@RequestBody ContraparteDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public ContraparteDTO update(@PathVariable Long id, @RequestBody ContraparteDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
