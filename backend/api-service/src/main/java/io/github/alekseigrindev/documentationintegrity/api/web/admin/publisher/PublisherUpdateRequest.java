package io.github.alekseigrindev.documentationintegrity.api.web.admin.publisher;

import jakarta.validation.constraints.NotBlank;

public record PublisherUpdateRequest(
        @NotBlank String name
) {
}
