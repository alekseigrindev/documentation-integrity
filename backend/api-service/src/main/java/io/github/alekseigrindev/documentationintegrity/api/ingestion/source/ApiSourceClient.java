package io.github.alekseigrindev.documentationintegrity.api.ingestion.source;

import io.github.alekseigrindev.documentationintegrity.api.ingestion.IngestionUnavailableException;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.source.SourceResponse;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.ListSourcesRequest;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.ListSourcesResponse;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.SourceServiceGrpc;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ApiSourceClient {

    private final SourceServiceGrpc.SourceServiceBlockingStub sourceStub;

    public List<SourceResponse> getAll() {
        ListSourcesRequest request = ListSourcesRequest.newBuilder().build();

        try {
            ListSourcesResponse response = sourceStub.listSources(request);

            return response.getSourcesList().stream()
                    .map(source -> new SourceResponse(
                            UUID.fromString(source.getId()),
                            UUID.fromString(source.getPublisherId()),
                            source.getConnectorType(),
                            source.getSourceKey(),
                            source.getName(),
                            source.hasDescription() ? source.getDescription() : null,
                            source.hasSourceUrl() ? URI.create(source.getSourceUrl()) : null,
                            source.hasLicenseName() ? source.getLicenseName() : null,
                            source.hasLicenseUrl() ? URI.create(source.getLicenseUrl()) : null,
                            source.hasAccessPolicyUrl() ? URI.create(source.getAccessPolicyUrl()) : null
                    ))
                    .toList();
        } catch (StatusRuntimeException e) {
            if (e.getStatus().getCode() == Status.Code.UNAVAILABLE) {
                throw new IngestionUnavailableException("Ingestion service is unavailable", e);
            }
            throw e;
        }

    }
}
