-- P2: drugi zapis Katarzyny (club_member_id 1) ze statusem BOOKED, na pilates (fitness_class_id 2),
-- żeby sprawdzić, że klubowicz z kilkoma pasującymi zapisami pojawia się w wyniku tylko raz
insert into class_booking (club_member_id, fitness_class_id, booked_at, status) values
    (1, 2, '2026-10-31 10:00:00', 'BOOKED');
