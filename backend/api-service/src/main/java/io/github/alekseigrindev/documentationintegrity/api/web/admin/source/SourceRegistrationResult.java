package io.github.alekseigrindev.documentationintegrity.api.web.admin.source;

public record SourceRegistrationResult(
        SourceResponse source,
        boolean created
) {
}
