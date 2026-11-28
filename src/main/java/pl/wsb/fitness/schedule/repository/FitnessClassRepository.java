package pl.wsb.fitness.schedule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.fitness.schedule.entity.FitnessClass;

import java.util.List;

/** Zajęcia z grafiku. Spring Data buduje zapytania z nazw metod. */
public interface FitnessClassRepository extends JpaRepository<FitnessClass, Long> {

    // P1: zajęcia trenera o podanym nazwisku, od najbliższego terminu (podkreślnik przechodzi przez relację trainer)
    List<FitnessClass> findByTrainer_LastNameOrderByStartsAtAsc(String lastName);
}
