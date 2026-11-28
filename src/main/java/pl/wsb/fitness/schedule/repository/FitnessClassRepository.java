package pl.wsb.fitness.schedule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.fitness.schedule.entity.FitnessClass;

import java.util.List;

/** Zajęcia z grafiku. Spring Data buduje zapytania z nazw metod. */
public interface FitnessClassRepository extends JpaRepository<FitnessClass, Long> {

    // P1: zajęcia trenera o podanym nazwisku, od najbliższego terminu (podkreślnik przechodzi przez relację trainer)
    List<FitnessClass> findByTrainer_LastNameOrderByStartsAtAsc(String lastName);

    // P3: obciążenie trenerów: liczba prowadzonych zajęć i łączna liczba minut, od największej liczby minut;
    // wynik to projekcja TrainerLoad, aliasy po "as" = nazwy getterów projekcji
    @Query("""
            select t.firstName as firstName, t.lastName as lastName,
                   count(c) as classes, sum(c.durationMinutes) as minutes
            from FitnessClass c join c.trainer t
            group by t.id, t.firstName, t.lastName
            order by sum(c.durationMinutes) desc
            """)
    List<TrainerLoad> trainerLoad();
}
