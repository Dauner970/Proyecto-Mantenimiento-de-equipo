package umg.edu.mantenimiento.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import umg.edu.mantenimiento.model.OrdenTrabajo;

public interface OrdenTrabajoRepository extends JpaRepository<OrdenTrabajo, Long> {
}
