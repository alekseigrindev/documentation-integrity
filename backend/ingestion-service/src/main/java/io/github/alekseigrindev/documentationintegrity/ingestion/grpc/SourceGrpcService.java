package io.github.alekseigrindev.documentationintegrity.ingestion.grpc;


import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.*;
import io.github.alekseigrindev.documentationintegrity.ingestion.source.Source;
import io.github.alekseigrindev.documentationintegrity.ingestion.source.SourceMapper;
import io.github.alekseigrindev.documentationintegrity.ingestion.source.SourceRegistrationResult;
import io.github.alekseigrindev.documentationintegrity.ingestion.source.SourceService;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.util.List;
import java.util.UUID;

@GrpcService
@RequiredArgsConstructor
public class SourceGrpcService extends SourceServiceGrpc.SourceServiceImplBase {

    private final SourceService sourceService;
    private final SourceMapper mapper;

    @Override
    public void listSources(
            ListSourcesRequest request,
            StreamObserver<ListSourcesResponse> responseObserver
    ) {
        List<Source> sources = sourceService.findAll();

        ListSourcesResponse response = ListSourcesResponse.newBuilder()
                .addAllSources(sources.stream().map(mapper::toProto).toList())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void registerSource (
            RegisterSourceRequest request,
            StreamObserver<RegisterSourceResponse> responseObserver
    ) {
        SourceRegistrationResult result = sourceService.register(mapper.toSourceRegistration(request));

        RegisterSourceResponse response = RegisterSourceResponse.newBuilder()
                .setSource(mapper.toProto(result.source()))
                .setCreated(result.created())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void updateSource (
            UpdateSourceRequest request,
            StreamObserver<UpdateSourceResponse> responseObserver
    ) {
        Source result = sourceService.update(
                UUID.fromString(request.getSourceId()),
                mapper.toSourceUpdate(request));

        UpdateSourceResponse response = UpdateSourceResponse.newBuilder()
                .setSource(mapper.toProto(result))
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

}
