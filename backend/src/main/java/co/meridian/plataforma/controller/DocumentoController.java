package co.meridian.plataforma.controller;

import co.meridian.plataforma.dto.DocumentoDTO;
import co.meridian.plataforma.service.DocumentoService;
import co.meridian.plataforma.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/documentos")
public class DocumentoController {
    private final DocumentoService service;
    private final PdfService pdf;

    public DocumentoController(DocumentoService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<DocumentoDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public DocumentoDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Documento", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DocumentoDTO create(@RequestBody DocumentoDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public DocumentoDTO update(@PathVariable Long id, @RequestBody DocumentoDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
