package io.github.alekseigrindev.documentationintegrity.api.ingestion;

public class IngestionUnavailableException extends RuntimeException {

    public IngestionUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
