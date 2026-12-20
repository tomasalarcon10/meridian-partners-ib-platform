package co.meridian.plataforma.repository;

import co.meridian.plataforma.model.Hito;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HitoRepository extends JpaRepository<Hito, Long> {
    List<Hito> findByMandatoId(Long id);
}
