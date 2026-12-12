package pl.wsb.fitness.schedule.web;

import org.springframework.web.bind.annotation.*;
import pl.wsb.fitness.schedule.application.FitnessClassService;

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

    // --- dodawanie (POST) i raport obciążenia trenerów (P3) ---
}
