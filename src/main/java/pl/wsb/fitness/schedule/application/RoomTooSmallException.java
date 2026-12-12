package pl.wsb.fitness.schedule.application;

/** Reguła biznesowa: limit miejsc na zajęciach nie może być większy niż pojemność sali. ApiErrors → 409. */
public class RoomTooSmallException extends RuntimeException {

    public RoomTooSmallException(String room, int maxPeople, int capacity) {
        super("Sala " + room + " mieści " + maxPeople + " osób, a zajęcia mają limit " + capacity);
    }
}