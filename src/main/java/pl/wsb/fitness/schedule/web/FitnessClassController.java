package pl.wsb.fitness.schedule.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.fitness.schedule.application.FitnessClassService;
import pl.wsb.fitness.schedule.dto.NewFitnessClassRequestDTO;

import java.net.URI;
import java.util.List;

/** REST API grafiku zajęć pod adresem /api/classes: przyjmuje żądanie, woła serwis i oddaje DTO. */
@RestController
@RequestMapping("/api/classes")
public class FitnessClassController {

    private final FitnessClassService service;

    public FitnessClassController(FitnessClassService service) {
        this.service = service;
    }

    // --- odczyt (GET): lista i jeden element ---

    // GET /api/classes: lista wszystkich zajęć
    @GetMapping
    public List<FitnessClassResponse> all() {
        return service.all();
    }

    // GET /api/classes/2: jedne zajęcia; {id} z adresu trafia do parametru id
    @GetMapping("/{id}")
    public FitnessClassResponse byId(@PathVariable Long id) {
        return service.byId(id);
    }

    // --- dodawanie (POST) i raport obciążenia trenerów (P3) ---

    // [POST] POST /api/classes: złe dane → 400, sukces → 201 + nagłówek Location
    @PostMapping
    public ResponseEntity<FitnessClassResponse> create(
            @Valid @RequestBody NewFitnessClassRequestDTO request) {
        FitnessClassResponse saved = service.create(request);
        // adres nowego elementu, np. http://localhost:8080/api/classes/7
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    // GET /api/classes/trainer-load: raport P3 (obciążenie trenerów)
    @GetMapping("/trainer-load")
    public List<TrainerLoadResponse> trainerLoad() {
        return service.trainerLoad();
    }
}
