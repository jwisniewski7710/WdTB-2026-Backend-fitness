package pl.wsb.fitness.schedule.repository;

/**
 * Projekcja: wiersz zestawienia „obciążenie trenerów” (P3). To nie encja, tylko kształt wyniku zapytania;
 * Spring Data wypełnia gettery wartościami kolumn o tych samych aliasach.
 */
public interface TrainerLoad {

    String getFirstName();

    String getLastName();

    long getClasses();

    Long getMinutes();
}
