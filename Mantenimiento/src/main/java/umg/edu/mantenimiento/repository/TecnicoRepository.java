package umg.edu.mantenimiento.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import umg.edu.mantenimiento.model.Tecnico;

public interface TecnicoRepository extends JpaRepository<Tecnico, Long> {
}
