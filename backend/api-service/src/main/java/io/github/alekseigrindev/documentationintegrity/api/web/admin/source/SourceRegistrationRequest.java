package io.github.alekseigrindev.documentationintegrity.api.web.admin.source;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.net.URI;
import java.util.UUID;

/**
 * Source registration request DTO
 */
public record SourceRegistrationRequest(
        @NotNull UUID publisherId,
        @NotNull String connectorType,
        @NotBlank String sourceKey,
        @NotBlank String name,
        String description,
        URI sourceUrl,
        String licenseName,
        URI licenseUrl,
        URI accessPolicyUrl
) {
}
