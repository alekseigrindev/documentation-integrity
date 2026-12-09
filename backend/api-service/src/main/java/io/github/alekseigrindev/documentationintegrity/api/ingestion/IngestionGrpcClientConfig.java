package io.github.alekseigrindev.documentationintegrity.api.ingestion;

import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.connector.v1.ConnectorServiceGrpc;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.publisher.v1.PublisherServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.SourceServiceGrpc;

@Configuration
public class IngestionGrpcClientConfig {

    //TODO replace usePlanetext() before production
    //TODO replace address and port with values from properties
    @Bean
    public ManagedChannel ingestionChanel() {
        return ManagedChannelBuilder
                .forAddress("localhost", 9090)
                .usePlaintext()
                .build();

    }

    @Bean
    public SourceServiceGrpc.SourceServiceBlockingStub sourceStub(
            ManagedChannel ingestionChanel
    ) {
        return SourceServiceGrpc.newBlockingStub(ingestionChanel);
    }

    @Bean
    public PublisherServiceGrpc.PublisherServiceBlockingStub publisherStub(
            ManagedChannel ingestionChanel
    ) {
        return PublisherServiceGrpc.newBlockingStub(ingestionChanel);
    }

    @Bean
    public ConnectorServiceGrpc.ConnectorServiceBlockingStub connectorStub(
            ManagedChannel ingestionChanel
    ) {
        return ConnectorServiceGrpc.newBlockingStub(ingestionChanel);
    }
}
