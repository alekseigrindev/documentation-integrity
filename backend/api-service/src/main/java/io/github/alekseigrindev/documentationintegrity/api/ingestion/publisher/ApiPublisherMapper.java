package io.github.alekseigrindev.documentationintegrity.api.ingestion.publisher;

import io.github.alekseigrindev.documentationintegrity.api.web.admin.publisher.PublisherRegistrationRequest;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.publisher.PublisherResponse;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.publisher.PublisherUpdateRequest;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.publisher.v1.Publisher;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.publisher.v1.RegisterPublisherRequest;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.publisher.v1.UpdatePublisherRequest;
import jakarta.validation.Valid;
import org.mapstruct.Mapper;

import java.util.UUID;

@Mapper(componentModel = "spring")
public interface ApiPublisherMapper {

    PublisherResponse toPublisherResponse(Publisher publisher);

    default RegisterPublisherRequest toRegisterPublisherRequest(
            PublisherRegistrationRequest request) {
        return RegisterPublisherRequest.newBuilder()
                .setName(request.name())
                .build();
    }

    default UpdatePublisherRequest toUpdatePublisherRequest(
            UUID publisherId,
            PublisherUpdateRequest request) {
        return UpdatePublisherRequest.newBuilder()
                .setPublisherId(publisherId.toString())
                .setName(request.name())
                .build();
    }
}
