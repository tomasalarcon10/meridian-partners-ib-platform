package co.meridian.plataforma.repository;

import co.meridian.plataforma.model.Mandato;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MandatoRepository extends JpaRepository<Mandato, Long> {
    List<Mandato> findByClienteId(Long id);
}
