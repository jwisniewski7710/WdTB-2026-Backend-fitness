package pl.wsb.fitness.schedule.web;

import pl.wsb.fitness.schedule.repository.TrainerLoad;

/** Wiersz raportu P3 „obciążenie trenerów” tak, jak widzi go klient API. */
public class TrainerLoadResponse {

    private final String trainer;
    private final long classes;
    private final long minutes;

    public TrainerLoadResponse(String trainer, long classes, long minutes) {
        this.trainer = trainer;
        this.classes = classes;
        this.minutes = minutes;
    }

    /** Mapowanie wiersza zapytania (projekcja TrainerLoad z LAB 04) na DTO; woła je serwis. */
    public static TrainerLoadResponse from(TrainerLoad row) {
        return new TrainerLoadResponse(
                row.getFirstName() + " " + row.getLastName(),
                row.getClasses(),
                row.getMinutes() == null ? 0 : row.getMinutes());
    }

    public String getTrainer() {
        return trainer;
    }

    public long getClasses() {
        return classes;
    }

    public long getMinutes() {
        return minutes;
    }
}
