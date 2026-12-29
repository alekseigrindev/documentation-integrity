package io.github.alekseigrindev.documentationintegrity.api.web.admin.run;

import java.util.UUID;

public record IngestionRunAcceptedResponse(
    UUID idempotencyKey,
    UUID sourceId
) {
}
