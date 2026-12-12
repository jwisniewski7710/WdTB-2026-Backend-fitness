package pl.wsb.fitness.schedule.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.fitness.schedule.entity.FitnessClass;
import pl.wsb.fitness.schedule.repository.FitnessClassRepository;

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

    // --- dodawanie (POST) i raport obciążenia trenerów (P3) ---
}
