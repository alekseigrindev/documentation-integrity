package io.github.alekseigrindev.documentationintegrity.api.ingestion.source;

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
}
