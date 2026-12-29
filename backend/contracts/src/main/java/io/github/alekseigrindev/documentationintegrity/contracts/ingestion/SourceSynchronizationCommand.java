package io.github.alekseigrindev.documentationintegrity.contracts.ingestion;

import java.util.UUID;

public record SourceSynchronizationCommand(
        int schemaVersion,
        String idempotencyKey,
        UUID sourceId
) {
}
