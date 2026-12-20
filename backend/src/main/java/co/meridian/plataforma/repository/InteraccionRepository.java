package co.meridian.plataforma.repository;

import co.meridian.plataforma.model.Interaccion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InteraccionRepository extends JpaRepository<Interaccion, Long> {
    List<Interaccion> findByContraparteId(Long id);
}
