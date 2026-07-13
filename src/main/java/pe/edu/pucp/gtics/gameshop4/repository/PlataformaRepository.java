package pe.edu.pucp.gtics.gameshop4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.pucp.gtics.gameshop4.entity.Plataforma;

@Repository
public interface PlataformaRepository extends JpaRepository<Plataforma, Integer> {
}
