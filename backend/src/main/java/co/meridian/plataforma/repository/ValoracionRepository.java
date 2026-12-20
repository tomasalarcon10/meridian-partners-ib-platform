package co.meridian.plataforma.repository;

import co.meridian.plataforma.model.Valoracion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ValoracionRepository extends JpaRepository<Valoracion, Long> {
    List<Valoracion> findByMandatoId(Long id);
}
