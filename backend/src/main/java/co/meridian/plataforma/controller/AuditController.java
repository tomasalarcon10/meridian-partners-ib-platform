package co.meridian.plataforma.controller;

import co.meridian.plataforma.model.RegistroAuditoria;
import co.meridian.plataforma.service.AuditService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/auditoria")
public class AuditController {
    private final AuditService audit;

    public AuditController(AuditService audit) {
        this.audit = audit;
    }

    @GetMapping
    public List<RegistroAuditoria> ultimos() {
        return audit.ultimos();
    }
}
