package pl.wsb.fitness.schedule.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.fitness.schedule.entity.FitnessClass;
import pl.wsb.fitness.schedule.repository.FitnessClassRepository;
import pl.wsb.fitness.schedule.web.FitnessClassResponse;

import java.util.List;

/** Logika grafiku zajęć: tu zapadają decyzje, a na zewnątrz wychodzą tylko DTO. */
@Service
@Transactional(readOnly = true)
public class FitnessClassService {

    private final FitnessClassRepository classes;

    public FitnessClassService(FitnessClassRepository classes) {
        this.classes = classes;
    }

    // --- odczyt (GET): lista i jeden element ---

    /** Wszystkie zajęcia z grafiku, od razu jako DTO. */
    public List<FitnessClassResponse> all() {
        return classes.findAll().stream().map(FitnessClassResponse::from).toList();
    }

    /** Jedne zajęcia po id; gdy ich nie ma, leci FitnessClassNotFoundException (404). */
    public FitnessClassResponse byId(Long id) {
        return FitnessClassResponse.from(find(id));
    }

    private FitnessClass find(Long id) {
        return classes.findById(id).orElseThrow(() -> new FitnessClassNotFoundException(id));
    }

    // --- dodawanie (POST) i raport obciążenia trenerów (P3) ---
}
