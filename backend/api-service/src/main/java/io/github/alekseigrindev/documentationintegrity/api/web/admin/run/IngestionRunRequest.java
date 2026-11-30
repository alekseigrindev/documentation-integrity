package io.github.alekseigrindev.documentationintegrity.api.web.admin.run;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public record IngestionRunRequest(
    @NotNull UUID requestId,
    @NotNull UUID sourceId
) {
}
