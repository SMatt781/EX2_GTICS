package pe.edu.pucp.gtics.gameshop4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.pucp.gtics.gameshop4.entity.Distribuidora;

@Repository
public interface DistribuidoraRepository extends JpaRepository<Distribuidora, Integer> {
}
