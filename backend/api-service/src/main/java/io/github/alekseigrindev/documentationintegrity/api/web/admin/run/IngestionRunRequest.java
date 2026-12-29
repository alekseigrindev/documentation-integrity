package io.github.alekseigrindev.documentationintegrity.api.web.admin.run;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record IngestionRunRequest(
    @NotNull UUID idempotencyKey,
    @NotNull UUID sourceId
) {
}
