package es.gimbernat.ejercicio4bloque4.controller;

import es.gimbernat.ejercicio4bloque4.model.Inscripcion;
import es.gimbernat.ejercicio4bloque4.model.Jugador;
import es.gimbernat.ejercicio4bloque4.model.Torneo;
import es.gimbernat.ejercicio4bloque4.repository.InscripcionRepository;
import es.gimbernat.ejercicio4bloque4.repository.JugadorRepository;
import es.gimbernat.ejercicio4bloque4.repository.TorneoRepository;
import es.gimbernat.ejercicio4bloque4.service.InscripcionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class InscripcionController {

    private InscripcionRepository inscripcionRepository;
    private JugadorRepository jugadorRepository;
    private TorneoRepository torneoRepository;

    public InscripcionController(InscripcionRepository inscripcionRepository,
                                 JugadorRepository jugadorRepository,
                                 TorneoRepository torneoRepository) {

        this.inscripcionRepository = inscripcionRepository;
        this.jugadorRepository = jugadorRepository;
        this.torneoRepository = torneoRepository;
    }

    @GetMapping("/inscripciones/{id}")
    public ResponseEntity<Inscripcion> getById(@PathVariable Long id) {

        Inscripcion i = inscripcionRepository.findById(id).orElse(null);

        if (i == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(i);
    }

    @PostMapping("/jugadores/{idJugador}/inscripciones")
    public ResponseEntity<String> crear(@PathVariable Long idJugador,
                                        @RequestBody Inscripcion inscripcion) {

        Jugador j = jugadorRepository.findById(idJugador).orElse(null);

        if (j == null) {
            return ResponseEntity.notFound().build();
        }

        inscripcion.setJugador(j);
        inscripcionRepository.save(inscripcion);

        return ResponseEntity.ok("OK");
    }

    @DeleteMapping("/inscripciones/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {

        Inscripcion i = inscripcionRepository.findById(id).orElse(null);

        if (i == null) {
            return ResponseEntity.notFound().build();
        }

        inscripcionRepository.delete(i);

        return ResponseEntity.ok("Eliminada");
    }

    @PutMapping("/inscripciones/{id}")
    public ResponseEntity<Inscripcion> update(@PathVariable Long id, @RequestBody Inscripcion nueva) {
        Inscripcion i = inscripcionRepository.findById(id).orElse(null);

        if (i == null) {
            return ResponseEntity.notFound().build();
        }

        nueva.setId(id);
        return ResponseEntity.ok(inscripcionRepository.save(nueva));
    }

    @GetMapping("/jugadores/{id}/inscripciones")
    public ResponseEntity<List<Inscripcion>> byJugador(@PathVariable Long id) {
        List<Inscripcion> lista = inscripcionRepository.findAll();
        List<Inscripcion> res = new ArrayList<>();

        for (Inscripcion i : lista) {
            if (i.getJugador().getId().equals(id)) {
                res.add(i);
            }
        }
        return ResponseEntity.ok(res);
    }

    @GetMapping("/torneos/{id}/inscripciones")
    public ResponseEntity<List<Inscripcion>> byTorneo(@PathVariable Long id) {
        List<Inscripcion> lista = inscripcionRepository.findAll();
        List<Inscripcion> res = new ArrayList<>();

        for (Inscripcion i : lista) {
            if (i.getTorneo().getId().equals(id)) {
                res.add(i);
            }
        }

        return ResponseEntity.ok(res);
    }
}