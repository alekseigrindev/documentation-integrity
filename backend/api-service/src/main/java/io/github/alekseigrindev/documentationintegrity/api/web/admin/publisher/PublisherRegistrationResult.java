package io.github.alekseigrindev.documentationintegrity.api.web.admin.publisher;

public record PublisherRegistrationResult(
        PublisherResponse publisher,
        boolean created
) {
}
