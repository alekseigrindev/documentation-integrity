package io.github.alekseigrindev.documentationintegrity.ingestion.grpc;


import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.ListSourcesRequest;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.ListSourcesResponse;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.SourceServiceGrpc;
import io.github.alekseigrindev.documentationintegrity.ingestion.source.Source;
import io.github.alekseigrindev.documentationintegrity.ingestion.source.SourceService;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.util.List;

@GrpcService
@RequiredArgsConstructor
public class SourceGrpcService extends SourceServiceGrpc.SourceServiceImplBase {

    private final SourceService sourceService;

    @Override
    public void listSources(
            ListSourcesRequest request,
            StreamObserver<ListSourcesResponse> responseObserver
    ) {
        List<Source> sources = sourceService.findAll();

        ListSourcesResponse response = ListSourcesResponse.newBuilder()
                .addAllSources(sources.stream().map(this::toProto).toList())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    private io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.Source toProto(Source source) {
        io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.Source.Builder builder =
                io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.Source.newBuilder()
                        .setId(source.getId().toString())
                        .setPublisherId(source.getPublisher().getId().toString())
                        .setConnectorType(source.getConnectorType().name())
                        .setSourceKey(source.getSourceKey())
                        .setName(source.getName());

        if (source.getDescription() != null) {
            builder.setDescription(source.getDescription());
        }
        if (source.getSourceUrl() != null) {
            builder.setSourceUrl(source.getSourceUrl().toString());
        }
        if (source.getLicenseName() != null) {
            builder.setLicenseName(source.getLicenseName());
        }
        if (source.getLicenseUrl() != null) {
            builder.setLicenseUrl(source.getLicenseUrl().toString());
        }
        if (source.getAccessPolicyUrl() != null) {
            builder.setAccessPolicyUrl(source.getAccessPolicyUrl().toString());
        }

        return builder.build();
    }
}
