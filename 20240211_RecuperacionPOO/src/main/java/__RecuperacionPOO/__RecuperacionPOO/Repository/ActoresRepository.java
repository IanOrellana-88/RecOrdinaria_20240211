package __RecuperacionPOO.__RecuperacionPOO.Repository;

import __RecuperacionPOO.__RecuperacionPOO.Entities.ActoresEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActoresRepository extends JpaRepository <ActoresEntity, Long> {
}
