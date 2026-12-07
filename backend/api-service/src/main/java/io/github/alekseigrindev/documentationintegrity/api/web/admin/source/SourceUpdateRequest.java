package io.github.alekseigrindev.documentationintegrity.api.web.admin.source;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.net.URI;
import java.util.UUID;

public record SourceUpdateRequest(
        @NotNull UUID publisherId,
        @NotNull String connectorType,
        @NotBlank String sourceKey,
        @NotBlank String name,
        URI sourceUrl
        ) {
}
