package DiagnosticoCRUD.FernandoVelasquez.Repositories;

import DiagnosticoCRUD.FernandoVelasquez.Entitie.RolEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RolRepository extends JpaRepository<RolEntity, Long> {

    Optional<RolEntity> findByRoleName(String roleName);
}
