package io.github.alekseigrindev.documentationintegrity.api.ingestion.publisher;

import io.github.alekseigrindev.documentationintegrity.api.web.admin.publisher.PublisherRegistrationRequest;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.publisher.PublisherRegistrationResult;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.publisher.PublisherResponse;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.publisher.PublisherUpdateRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ApiPublisherService {

    private final ApiPublisherClient publisherClient;

    public List<PublisherResponse> getAll() {
        return publisherClient.getAll();
    }

    public PublisherRegistrationResult registerPublisher(PublisherRegistrationRequest request) {
        return publisherClient.registerPublisher(request);
    }

    public PublisherResponse updatePublisher(UUID publisherId, PublisherUpdateRequest request) {
        return publisherClient.updatePublisher(publisherId, request);
    }
}
