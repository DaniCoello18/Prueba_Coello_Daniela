package central.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import central.model.Mensaje;

public interface MensajeRepository extends JpaRepository<Mensaje, Long> {
}
