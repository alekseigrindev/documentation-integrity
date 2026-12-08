package io.github.alekseigrindev.documentationintegrity.ingestion.publisher;

import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.publisher.v1.RegisterPublisherRequest;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.publisher.v1.UpdatePublisherRequest;
import io.github.alekseigrindev.documentationintegrity.ingestion.command.PublisherRegistration;
import io.github.alekseigrindev.documentationintegrity.ingestion.command.PublisherUpdate;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PublisherMapper {


    default io.github.alekseigrindev.documentationintegrity.contracts.ingestion.publisher.v1.Publisher toProto(
            Publisher publisher
    ) {
        return io.github.alekseigrindev.documentationintegrity.contracts.ingestion.publisher.v1.Publisher.newBuilder()
                .setId(publisher.getId().toString())
                .setName(publisher.getName())
                .build();
    }

    PublisherRegistration toPublisherRegistration(RegisterPublisherRequest request);

    PublisherUpdate toPublisherUpdate(UpdatePublisherRequest request);
}
