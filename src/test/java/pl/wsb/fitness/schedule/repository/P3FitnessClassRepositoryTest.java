package pl.wsb.fitness.schedule.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3FitnessClassRepositoryTest {

    @Autowired
    private FitnessClassRepository classes;

    @Test
    @DisplayName("P3 Jak obciążeni są nasi trenerzy? Liczba zajęć i łączna liczba minut, od największej liczby minut.")
    void p3TrainerLoad() {
        List<TrainerLoad> rows = classes.trainerLoad();

        // Agata: pilates 55 + zumba 60 = 115 min, Marta: joga 60 min, Paweł: crossfit 45 min
        assertThat(rows).extracting(TrainerLoad::getLastName)
                .containsExactly("Nowicka", "Zielińska", "Krawczyk");
        assertThat(rows.get(0).getClasses()).isEqualTo(2);
        assertThat(rows.get(0).getMinutes()).isEqualTo(115L);
    }
}
