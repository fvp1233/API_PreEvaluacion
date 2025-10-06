package DiagnosticoCRUD.FernandoVelasquez.Repositories;

import DiagnosticoCRUD.FernandoVelasquez.Entitie.PersonEntitie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonRepository extends JpaRepository<PersonEntitie, Long> {
}
