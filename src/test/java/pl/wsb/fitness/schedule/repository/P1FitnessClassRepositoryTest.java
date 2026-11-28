package pl.wsb.fitness.schedule.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.fitness.schedule.entity.FitnessClass;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1FitnessClassRepositoryTest {

    @Autowired
    private FitnessClassRepository classes;

    @Test
    @DisplayName("P1 Jakie zajęcia prowadzi trener o podanym nazwisku? Od najbliższego terminu.")
    void p1ClassesOfTrainer() {
        List<FitnessClass> found = classes.findByTrainer_LastNameOrderByStartsAtAsc("Nowicka");

        // Agata Nowicka prowadzi pilates (2.11) i zumbę (4.11)
        assertThat(found).extracting(FitnessClass::getName)
                .containsExactly("Pilates dla każdego", "Zumba party");
    }
}
