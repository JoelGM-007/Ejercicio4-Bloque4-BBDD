package es.gimbernat.ejercicio4bloque4.repository;

import es.gimbernat.ejercicio4bloque4.model.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JugadorRepository extends JpaRepository<Jugador, Long> {
}
