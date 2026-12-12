package pl.wsb.fitness.schedule.web;

import pl.wsb.fitness.schedule.entity.ClassCategory;
import pl.wsb.fitness.schedule.entity.FitnessClass;

import java.time.LocalDateTime;

/** Zajęcia z grafiku tak, jak widzi je klient API (encja FitnessClass nie wychodzi poza serwis). */
public class FitnessClassResponse {

    private final Long id;
    private final String name;
    private final ClassCategory category;
    private final LocalDateTime startsAt;
    private final Integer durationMinutes;
    private final Integer capacity;
    private final String room;
    private final String trainer;

    public FitnessClassResponse(Long id, String name, ClassCategory category, LocalDateTime startsAt,
                                Integer durationMinutes, Integer capacity, String room, String trainer) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.startsAt = startsAt;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
        this.room = room;
        this.trainer = trainer;
    }

    /** Mapowanie encji na DTO; woła je serwis. Zamiast całych obiektów sali i trenera podajemy ich nazwy. */
    public static FitnessClassResponse from(FitnessClass c) {
        return new FitnessClassResponse(
                c.getId(),
                c.getName(),
                c.getCategory(),
                c.getStartsAt(),
                c.getDurationMinutes(),
                c.getCapacity(),
                c.getRoom().getName(),
                c.getTrainer().getFirstName() + " " + c.getTrainer().getLastName());
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ClassCategory getCategory() {
        return category;
    }

    public LocalDateTime getStartsAt() {
        return startsAt;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public String getRoom() {
        return room;
    }

    public String getTrainer() {
        return trainer;
    }
}
