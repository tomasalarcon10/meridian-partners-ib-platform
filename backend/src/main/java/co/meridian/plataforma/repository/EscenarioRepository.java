package co.meridian.plataforma.repository;

import co.meridian.plataforma.model.Escenario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EscenarioRepository extends JpaRepository<Escenario, Long> {
    List<Escenario> findByValoracionId(Long id);
}
