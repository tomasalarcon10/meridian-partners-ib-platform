package co.meridian.plataforma.repository;

import co.meridian.plataforma.model.RegistroHoras;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RegistroHorasRepository extends JpaRepository<RegistroHoras, Long> {
    List<RegistroHoras> findByAsignacionId(Long id);
}
