package pl.wsb.fitness.schedule.application;

/** Nie ma zajęć o podanym id; ApiErrors zamienia ten wyjątek na odpowiedź 404. */
public class FitnessClassNotFoundException extends RuntimeException {

    public FitnessClassNotFoundException(Long id) {
        super("Nie ma zajęć o id " + id);
    }
}
