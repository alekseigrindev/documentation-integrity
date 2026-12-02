package io.github.alekseigrindev.documentationintegrity.api.web;

import io.github.alekseigrindev.documentationintegrity.api.ingestion.IngestionUnavailableException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(IngestionUnavailableException.class)
    public ProblemDetail handleIngestionUnavailable(IngestionUnavailableException e) {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Ingestion service is unavailable. Try again later."
        );
    }


}
