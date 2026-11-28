package pl.wsb.fitness.member.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.fitness.booking.entity.BookingStatus;
import pl.wsb.fitness.member.entity.ClubMember;

import java.util.List;

/** Klubowicze. P2: klubowicze wybrani po warunku na ich zapisach, czyli „od drugiej strony” relacji. */
public interface ClubMemberRepository extends JpaRepository<ClubMember, Long> {

    // P2: klubowicze z co najmniej jednym zapisem o podanym statusie; distinct, żeby każdy był w wyniku tylko raz
    @Query("""
            select distinct m
            from ClassBooking b join b.member m
            where b.status = :status
            order by m.lastName
            """)
    List<ClubMember> membersWithBookingStatus(@Param("status") BookingStatus status);
}
