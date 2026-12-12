package pl.wsb.fitness.schedule.application;

/** Nie ma sali albo trenera o podanym id. ApiErrors zamienia ten wyjątek na 404. */
public class NotFoundException extends RuntimeException {

    public NotFoundException(String what, Long id) {
        super("Nie ma " + what + " o id " + id);
    }
}