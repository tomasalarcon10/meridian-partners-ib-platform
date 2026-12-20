package co.meridian.plataforma.controller;

import co.meridian.plataforma.service.ExternalServices;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/externo")
public class ExternalController {
    private final ExternalServices ext;

    public ExternalController(ExternalServices ext) {
        this.ext = ext;
    }

    @GetMapping("/sarlaft/{nit}")
    public Map<String, Object> sarlaft(@PathVariable String nit) {
        return ext.sarlaft(nit);
    }
}
