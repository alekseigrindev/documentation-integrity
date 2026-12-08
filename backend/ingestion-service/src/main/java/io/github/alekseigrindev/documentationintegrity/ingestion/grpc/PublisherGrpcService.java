package io.github.alekseigrindev.documentationintegrity.ingestion.grpc;

import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.publisher.v1.*;
import io.github.alekseigrindev.documentationintegrity.ingestion.publisher.Publisher;
import io.github.alekseigrindev.documentationintegrity.ingestion.publisher.PublisherMapper;
import io.github.alekseigrindev.documentationintegrity.ingestion.publisher.PublisherRegistrationResult;
import io.github.alekseigrindev.documentationintegrity.ingestion.publisher.PublisherService;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.util.List;
import java.util.UUID;

@GrpcService
@RequiredArgsConstructor
public class PublisherGrpcService extends PublisherServiceGrpc.PublisherServiceImplBase {
    private final PublisherService publisherService;
    private final PublisherMapper mapper;

    @Override
    public void listPublishers(
            ListPublishersRequest request,
            StreamObserver<ListPublishersResponse> responseObserver
    ) {
        List<Publisher> publishers = publisherService.findAll();

        ListPublishersResponse response = ListPublishersResponse.newBuilder()
                .addAllPublishers(publishers.stream().map(mapper::toProto).toList())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void registerPublisher(
            RegisterPublisherRequest request,
            StreamObserver<RegisterPublisherResponse> responseObserver
    ) {
        PublisherRegistrationResult result = publisherService.register(mapper.toPublisherRegistration(request));

        RegisterPublisherResponse response = RegisterPublisherResponse.newBuilder()
                .setPublisher(mapper.toProto(result.publisher()))
                .setCreated(result.created())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void updatePublisher(
            UpdatePublisherRequest request,
            StreamObserver<UpdatePublisherResponse> responseObserver
    ) {

        Publisher updatedPublisher = publisherService.update(
                UUID.fromString(request.getPublisherId()),
                mapper.toPublisherUpdate(request)
        );

        UpdatePublisherResponse response = UpdatePublisherResponse.newBuilder()
                .setPublisher(mapper.toProto(updatedPublisher))
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
