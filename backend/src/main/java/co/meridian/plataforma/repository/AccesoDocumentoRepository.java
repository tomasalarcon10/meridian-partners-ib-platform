package co.meridian.plataforma.repository;

import co.meridian.plataforma.model.AccesoDocumento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AccesoDocumentoRepository extends JpaRepository<AccesoDocumento, Long> {
    List<AccesoDocumento> findByDocumentoId(Long id);
}
