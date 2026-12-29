package io.github.alekseigrindev.documentationintegrity.ingestion.kafka;

import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.SourceSynchronizationCommand;
import io.github.alekseigrindev.documentationintegrity.ingestion.run.IngestionRunService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SourceSynchronizationConsumer {

    private final IngestionRunService ingestionRunService;

    @KafkaListener(topics = "source-synchronization-commands.v1")
    public void consumeSourceSynchronizationCommand(SourceSynchronizationCommand command) {
        ingestionRunService.start(
                command.sourceId(),
                command.idempotencyKey());
    }

}
