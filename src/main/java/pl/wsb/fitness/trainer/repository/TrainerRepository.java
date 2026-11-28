package pl.wsb.fitness.trainer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.fitness.trainer.entity.Trainer;

/** Repozytorium trenerów: na razie bez własnych metod, wystarczą odziedziczone (findAll, findById, save…). */
public interface TrainerRepository extends JpaRepository<Trainer, Long> {
}
