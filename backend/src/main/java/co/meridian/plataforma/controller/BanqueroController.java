package co.meridian.plataforma.controller;

import co.meridian.plataforma.dto.BanqueroDTO;
import co.meridian.plataforma.service.BanqueroService;
import co.meridian.plataforma.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/banqueros")
public class BanqueroController {
    private final BanqueroService service;
    private final PdfService pdf;

    public BanqueroController(BanqueroService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<BanqueroDTO> list(@RequestParam(required = false) Long parentId) {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public BanqueroDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Banquero", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BanqueroDTO create(@RequestBody BanqueroDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public BanqueroDTO update(@PathVariable Long id, @RequestBody BanqueroDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
