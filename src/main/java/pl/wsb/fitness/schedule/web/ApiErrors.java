package pl.wsb.fitness.schedule.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.fitness.schedule.application.FitnessClassNotFoundException;

/** Wspólna obsługa błędów API: każdy wyjątek zamieniamy na odpowiedź ProblemDetail z właściwym kodem. */
@RestControllerAdvice
public class ApiErrors {

    // GET /api/classes/{id}: nie ma takich zajęć
    @ExceptionHandler(FitnessClassNotFoundException.class)
    public ProblemDetail notFound(FitnessClassNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }
}
