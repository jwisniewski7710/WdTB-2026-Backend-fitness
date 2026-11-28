package pl.wsb.fitness.member.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.fitness.booking.entity.BookingStatus;
import pl.wsb.fitness.member.entity.ClubMember;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2ClubMemberRepositoryTest {

    @Autowired
    private ClubMemberRepository members;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Którzy klubowicze mają co najmniej jeden zapis na zajęcia o podanym statusie? Każdy klubowicz tylko raz.")
    void p2MembersWithBookingStatus() {
        // Katarzyna ma dwa zapisy BOOKED (zumba z data.sql, pilates z p2.sql), a w wyniku jest raz
        List<ClubMember> booked = members.membersWithBookingStatus(BookingStatus.BOOKED);
        assertThat(booked).extracting(ClubMember::getLastName).containsExactly("Mazur");

        // ATTENDED: Tomasz i Katarzyna, posortowani po nazwisku
        List<ClubMember> attended = members.membersWithBookingStatus(BookingStatus.ATTENDED);
        assertThat(attended).extracting(ClubMember::getLastName).containsExactly("Lewandowski", "Mazur");
    }
}
