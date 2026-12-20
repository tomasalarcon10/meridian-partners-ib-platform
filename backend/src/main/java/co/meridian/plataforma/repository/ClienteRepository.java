package co.meridian.plataforma.repository;

import co.meridian.plataforma.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
