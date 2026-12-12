package pl.wsb.fitness.schedule.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.fitness.schedule.dto.NewFitnessClassRequestDTO;
import pl.wsb.fitness.schedule.entity.FitnessClass;
import pl.wsb.fitness.schedule.entity.Room;
import pl.wsb.fitness.schedule.repository.FitnessClassRepository;
import pl.wsb.fitness.schedule.repository.RoomRepository;
import pl.wsb.fitness.schedule.web.FitnessClassResponse;
import pl.wsb.fitness.schedule.web.TrainerLoadResponse;
import pl.wsb.fitness.trainer.entity.Trainer;
import pl.wsb.fitness.trainer.repository.TrainerRepository;

import java.util.List;

/** Logika grafiku zajęć: tu zapadają decyzje, a na zewnątrz wychodzą tylko DTO. */
@Service
@Transactional(readOnly = true)
public class FitnessClassService {

    private final FitnessClassRepository classes;
    private final RoomRepository rooms;          // [POST]
    private final TrainerRepository trainers;    // [POST]

    public FitnessClassService(FitnessClassRepository classes, RoomRepository rooms,
                               TrainerRepository trainers) {
        this.classes = classes;
        this.rooms = rooms;                      // [POST]
        this.trainers = trainers;                // [POST]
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

    // [POST] nowe zajęcia: sprawdza salę, trenera i limit miejsc, zapisuje i oddaje DTO
    @Transactional                               // zapis, więc bez readOnly
    public FitnessClassResponse create(NewFitnessClassRequestDTO request) {
        Room room = rooms.findById(request.getRoomId())
                .orElseThrow(() -> new NotFoundException("sali", request.getRoomId()));
        Trainer trainer = trainers.findById(request.getTrainerId())
                .orElseThrow(() -> new NotFoundException("trenera", request.getTrainerId()));

        // reguła biznesowa: na zajęcia nie wpuścimy więcej osób, niż mieści sala
        if (request.getCapacity() > room.getMaxPeople()) {
            throw new RoomTooSmallException(room.getName(), room.getMaxPeople(), request.getCapacity());
        }

        FitnessClass saved = classes.save(new FitnessClass(
                request.getName(), request.getCategory(), request.getStartsAt(),
                request.getDurationMinutes(), request.getCapacity(), room, trainer));
        return FitnessClassResponse.from(saved);
    }

    // raport P3: liczba zajęć i łączna liczba minut każdego trenera, od największej liczby minut
    public List<TrainerLoadResponse> trainerLoad() {
        return classes.trainerLoad().stream().map(TrainerLoadResponse::from).toList();
    }
}
