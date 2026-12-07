package io.github.alekseigrindev.documentationintegrity.api.ingestion.source;

import io.github.alekseigrindev.documentationintegrity.api.ingestion.IngestionUnavailableException;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.source.SourceRegistrationRequest;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.source.SourceRegistrationResult;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.source.SourceResponse;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.source.SourceUpdateRequest;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.*;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ApiSourceClient {

    private final SourceServiceGrpc.SourceServiceBlockingStub sourceStub;
    private final ApiSourceMapper mapper;

    public List<SourceResponse> getAll() {
        ListSourcesRequest request = ListSourcesRequest.newBuilder().build();

        try {
            ListSourcesResponse response = sourceStub.listSources(request);

            return response.getSourcesList().stream()
                    .map(mapper::toSourceResponse)
                    .toList();
        } catch (StatusRuntimeException e) {
            if (e.getStatus().getCode() == Status.Code.UNAVAILABLE) {
                throw new IngestionUnavailableException("Ingestion service is unavailable", e);
            }
            throw e;
        }
    }

    public SourceRegistrationResult registerSource(SourceRegistrationRequest request) {
        RegisterSourceRequest grpcRequest = mapper.toRegisterSourceRequest(request);

        try {
            RegisterSourceResponse response = sourceStub.registerSource(grpcRequest);
            return new SourceRegistrationResult(
                    mapper.toSourceResponse(response.getSource()),
                    response.getCreated()
            );
        } catch (StatusRuntimeException e) {
            if (e.getStatus().getCode() == Status.Code.UNAVAILABLE) {
                throw new IngestionUnavailableException("Ingestion service is unavailable", e);
            }
            throw e;
        }
    }

    public SourceResponse updateSource(UUID sourceId, SourceUpdateRequest request) {
        UpdateSourceRequest grpcRequest = mapper.toUpdateSourceRequest(sourceId, request);

        try {
            UpdateSourceResponse response = sourceStub.updateSource(grpcRequest);
            return mapper.toSourceResponse(response.getSource());
        } catch (StatusRuntimeException e) {
            if (e.getStatus().getCode() == Status.Code.UNAVAILABLE) {
                throw new IngestionUnavailableException("Ingestion service is unavailable", e);
            }
            throw e;
        }
    }
}
