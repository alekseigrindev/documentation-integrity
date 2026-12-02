package io.github.alekseigrindev.documentationintegrity.api.ingestion.run;

import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.SourceSynchronizationCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
@RequiredArgsConstructor
public class SourceSynchronizationPublisher {
    private final KafkaTemplate<String, SourceSynchronizationCommand> kafkaTemplate;

    public CompletableFuture<Void> publish(
            SourceSynchronizationCommand command
    ) {
        return kafkaTemplate.sendDefault(
                command.sourceId().toString(),
                command
        ).thenApply(result -> null);
    }
}
