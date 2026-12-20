package co.meridian.plataforma.repository;

import co.meridian.plataforma.model.Asignacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AsignacionRepository extends JpaRepository<Asignacion, Long> {
    List<Asignacion> findByBanqueroId(Long id);
}
