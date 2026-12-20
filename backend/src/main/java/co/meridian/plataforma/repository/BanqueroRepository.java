package co.meridian.plataforma.repository;

import co.meridian.plataforma.model.Banquero;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BanqueroRepository extends JpaRepository<Banquero, Long> {
}
