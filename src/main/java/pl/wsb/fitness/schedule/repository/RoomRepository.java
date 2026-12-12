package pl.wsb.fitness.schedule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.fitness.schedule.entity.Room;

/** Sale klubu. Wystarczą odziedziczone metody: findById, findAll, save. */
public interface RoomRepository extends JpaRepository<Room, Long> {
}