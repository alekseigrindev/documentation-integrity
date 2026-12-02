package io.github.alekseigrindev.documentationintegrity.api.web.admin.source;

import java.net.URI;
import java.util.UUID;

/**
 * Public representation of a registered documentation source.
 */
public record SourceResponse(
        UUID id,
        UUID publisherId,
        String connectorType,
        String sourceKey,
        String name,
        String description,
        URI sourceUrl,
        String licenseName,
        URI licenseUrl,
        URI accessPolicyUrl
) {
}
