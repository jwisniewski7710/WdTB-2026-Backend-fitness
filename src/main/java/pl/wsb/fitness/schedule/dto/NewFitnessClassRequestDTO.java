package pl.wsb.fitness.schedule.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import pl.wsb.fitness.schedule.entity.ClassCategory;

import java.time.LocalDateTime;

/** Dane nowych zajęć wysyłane przez klienta. Bez id: numer nadaje baza. */
public class NewFitnessClassRequestDTO {

    @NotBlank
    @Size(max = 60)                 // tyle mieści kolumna name
    private String name;

    @NotNull
    private ClassCategory category; // np. "YOGA"; inna wartość → 400

    @NotNull
    @Future                         // zajęć w przeszłości nie dodajemy
    private LocalDateTime startsAt;

    @NotNull
    @Positive
    @Max(240)
    private Integer durationMinutes;

    @NotNull
    @Positive
    private Integer capacity;

    @NotNull
    private Long roomId;            // klient podaje numer sali, nie całą salę

    @NotNull
    private Long trainerId;

    // gettery i settery: Jackson potrzebuje setterów, żeby wpisać tu dane z JSON-a
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public ClassCategory getCategory() { return category; }
    public void setCategory(ClassCategory category) { this.category = category; }
    public LocalDateTime getStartsAt() { return startsAt; }
    public void setStartsAt(LocalDateTime startsAt) { this.startsAt = startsAt; }
    public Integer getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public Long getRoomId() { return roomId; }
    public void setRoomId(Long roomId) { this.roomId = roomId; }
    public Long getTrainerId() { return trainerId; }
    public void setTrainerId(Long trainerId) { this.trainerId = trainerId; }
}