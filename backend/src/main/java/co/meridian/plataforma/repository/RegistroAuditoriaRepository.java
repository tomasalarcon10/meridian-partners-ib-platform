package co.meridian.plataforma.repository;

import co.meridian.plataforma.model.RegistroAuditoria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RegistroAuditoriaRepository extends JpaRepository<RegistroAuditoria, Long> {
    List<RegistroAuditoria> findTop100ByOrderByIdDesc();
}
