package es.gimbernat.ejercicio4bloque4.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="inscripciones")
public class Inscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fechaInscripcion;
    private String categoria;
    private Integer posicion;
    private boolean pagado;

    @ManyToOne
    @JoinColumn(name = "jugador_id")
    private Jugador jugador;

    @ManyToOne
    @JoinColumn(name = "torneo_id")
    private Torneo torneo;

    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTorneo(Torneo torneo) {
        this.torneo = torneo;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Torneo getTorneo() {
        return torneo;
    }
}
