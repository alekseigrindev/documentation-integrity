package io.github.alekseigrindev.documentationintegrity.api.ingestion.publisher;

import io.github.alekseigrindev.documentationintegrity.api.ingestion.IngestionUnavailableException;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.publisher.PublisherRegistrationRequest;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.publisher.PublisherRegistrationResult;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.publisher.PublisherResponse;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.publisher.PublisherUpdateRequest;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.publisher.v1.*;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ApiPublisherClient {

    private final PublisherServiceGrpc.PublisherServiceBlockingStub publisherStub;
    private final ApiPublisherMapper mapper;

    public List<PublisherResponse> getAll() {
        ListPublishersRequest request = ListPublishersRequest.newBuilder().build();

        try {
            ListPublishersResponse response = publisherStub.listPublishers(request);

            return response.getPublishersList().stream()
                    .map(mapper::toPublisherResponse)
                    .toList();
        } catch (StatusRuntimeException e) {
            if (e.getStatus().getCode() == Status.Code.UNAVAILABLE) {
                throw new IngestionUnavailableException("Ingestion service is unavailable", e);
            }
            throw e;
        }
    }

    public PublisherRegistrationResult registerPublisher(PublisherRegistrationRequest request) {
        RegisterPublisherRequest registerPublisherRequest = mapper.toRegisterPublisherRequest(request);

        try {
            RegisterPublisherResponse response = publisherStub.registerPublisher(registerPublisherRequest);

            return new PublisherRegistrationResult(
                    mapper.toPublisherResponse(response.getPublisher()),
                    response.getCreated()
            );
        } catch (StatusRuntimeException e) {
            if (e.getStatus().getCode() == Status.Code.UNAVAILABLE) {
                throw new IngestionUnavailableException("Ingestion service is unavailable", e);
            }
            throw e;
        }
    }

    public PublisherResponse updatePublisher(UUID publisherId, PublisherUpdateRequest request) {
        UpdatePublisherRequest updatePublisherRequers = mapper.toUpdatePublisherRequest(publisherId, request);

        try {
            UpdatePublisherResponse response = publisherStub.updatePublisher(updatePublisherRequers);
            return mapper.toPublisherResponse(response.getPublisher());
        } catch (StatusRuntimeException e) {
            if (e.getStatus().getCode() == Status.Code.UNAVAILABLE) {
                throw new IngestionUnavailableException("Ingestion service is unavailable", e);
            }
            throw e;
        }
    }
}
