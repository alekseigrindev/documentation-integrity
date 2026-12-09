package io.github.alekseigrindev.documentationintegrity.api.ingestion.connector;

import io.github.alekseigrindev.documentationintegrity.api.ingestion.IngestionUnavailableException;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.connector.ConnectorResponse;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.connector.v1.ConnectorServiceGrpc;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.connector.v1.ListConnectorsRequest;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.connector.v1.ListConnectorsResponse;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ApiConnectorClient {

    private final ApiConnectorMapper mapper;
    private final ConnectorServiceGrpc.ConnectorServiceBlockingStub stub;

    public List<ConnectorResponse> getAll() {
        ListConnectorsRequest request = ListConnectorsRequest.newBuilder().build();

        try {
            ListConnectorsResponse response = stub.listConnectors(request);

            return response.getConnectorsList()
                    .stream()
                    .map(mapper::toConnectorResponse)
                    .toList();
        } catch (StatusRuntimeException e) {
            if (e.getStatus().getCode() == Status.Code.UNAVAILABLE) {
                throw new IngestionUnavailableException("Ingestion service is unavailable", e);
            }
            throw e;
        }
    }
}
