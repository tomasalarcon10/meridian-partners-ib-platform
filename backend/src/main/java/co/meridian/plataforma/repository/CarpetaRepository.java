package co.meridian.plataforma.repository;

import co.meridian.plataforma.model.Carpeta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CarpetaRepository extends JpaRepository<Carpeta, Long> {
    List<Carpeta> findByMandatoId(Long id);
}
