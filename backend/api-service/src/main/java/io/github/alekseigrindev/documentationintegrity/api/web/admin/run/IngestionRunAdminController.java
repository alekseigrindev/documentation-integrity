package io.github.alekseigrindev.documentationintegrity.api.web.admin.run;

import io.github.alekseigrindev.documentationintegrity.api.ingestion.run.SourceSynchronizationPublisher;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.SourceSynchronizationCommand;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/admin/ingestion-runs")
@RequiredArgsConstructor
public class IngestionRunAdminController {

    private final SourceSynchronizationPublisher sourceSynchronizationPublisher;

    @PostMapping
    public CompletableFuture<ResponseEntity<IngestionRunAcceptedResponse>> runIngestion(
            @Valid @RequestBody IngestionRunRequest request
    ) {
        SourceSynchronizationCommand command = new SourceSynchronizationCommand(
                1,
                request.idempotencyKey().toString(),
                request.sourceId()
        );
        return sourceSynchronizationPublisher.publish(command)
                .thenApply(ignored -> ResponseEntity.accepted().body(
                        new IngestionRunAcceptedResponse(
                                request.idempotencyKey(),
                                command.sourceId()
                        )
                ));
    }

    @ExceptionHandler({
            org.apache.kafka.common.KafkaException.class,
            org.springframework.kafka.KafkaException.class
    })
    public ProblemDetail handlerPublicationFailure() {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Unable to confirm synchronization request publication. "
                        + "Retry using the same requestId."
        );
    }
}
