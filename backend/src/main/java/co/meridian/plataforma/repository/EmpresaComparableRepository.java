package co.meridian.plataforma.repository;

import co.meridian.plataforma.model.EmpresaComparable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmpresaComparableRepository extends JpaRepository<EmpresaComparable, Long> {
    List<EmpresaComparable> findByValoracionId(Long id);
}
