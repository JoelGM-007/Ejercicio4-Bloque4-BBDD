package es.gimbernat.ejercicio4bloque4.repository;

import es.gimbernat.ejercicio4bloque4.model.Torneo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TorneoRepository extends JpaRepository<Torneo, Long> {
}
