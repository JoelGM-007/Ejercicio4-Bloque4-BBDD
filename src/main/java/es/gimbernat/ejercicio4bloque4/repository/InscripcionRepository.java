package es.gimbernat.ejercicio4bloque4.repository;

import es.gimbernat.ejercicio4bloque4.model.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {
}
