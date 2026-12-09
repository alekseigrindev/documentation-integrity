package io.github.alekseigrindev.documentationintegrity.ingestion.grpc;

import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.connector.v1.Connector;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.connector.v1.ConnectorServiceGrpc;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.connector.v1.ListConnectorsRequest;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.connector.v1.ListConnectorsResponse;
import io.github.alekseigrindev.documentationintegrity.ingestion.connector.ConnectorType;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.util.Arrays;
import java.util.List;

@GrpcService
@RequiredArgsConstructor
public class ConnectorGrpcService extends ConnectorServiceGrpc.ConnectorServiceImplBase {

    @Override
    public void listConnectors(
            ListConnectorsRequest request,
            StreamObserver<ListConnectorsResponse> responseObserver
    ) {
        List<Connector> connectors = Arrays.stream(ConnectorType.values())
                .filter(ConnectorType::isActive)
                .map(type -> Connector.newBuilder()
                        .setType(type.getAlias())
                        .setDescription(type.getDescription())
                        .build())
                .toList();
        
        ListConnectorsResponse response = ListConnectorsResponse.newBuilder()
                .addAllConnectors(connectors)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
