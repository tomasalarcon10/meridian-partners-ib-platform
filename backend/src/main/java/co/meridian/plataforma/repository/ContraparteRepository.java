package co.meridian.plataforma.repository;

import co.meridian.plataforma.model.Contraparte;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContraparteRepository extends JpaRepository<Contraparte, Long> {
    List<Contraparte> findByMandatoId(Long id);
}
