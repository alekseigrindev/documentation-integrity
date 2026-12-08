package io.github.alekseigrindev.documentationintegrity.api.web.admin.publisher;

import jakarta.validation.constraints.NotBlank;

public record PublisherRegistrationRequest(
        @NotBlank String name
) {
}
