package io.github.alekseigrindev.documentationintegrity.api.ingestion.source;

import io.github.alekseigrindev.documentationintegrity.api.web.admin.source.SourceRegistrationRequest;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.source.SourceResponse;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.source.SourceUpdateRequest;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.RegisterSourceRequest;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.Source;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.UpdateSourceRequest;
import org.mapstruct.Mapper;

import java.net.URI;
import java.util.UUID;

@Mapper(componentModel = "spring")
public interface ApiSourceMapper {

    SourceResponse toSourceResponse(Source source);

    default URI toUri(String value) {
        return value == null ? null : URI.create(value);
    }



    default RegisterSourceRequest toRegisterSourceRequest(SourceRegistrationRequest request) {
        RegisterSourceRequest.Builder builder = RegisterSourceRequest.newBuilder()
                .setPublisherId(request.publisherId().toString())
                .setConnectorType(request.connectorType())
                .setSourceKey(request.sourceKey())
                .setName(request.name());

        if (request.description() != null) {
            builder.setDescription(request.description());
        }
        if (request.sourceUrl() != null) {
            builder.setSourceUrl(request.sourceUrl().toString());
        }
        if (request.licenseName() != null) {
            builder.setLicenseName(request.licenseName());
        }
        if (request.licenseUrl() != null) {
            builder.setLicenseUrl(request.licenseUrl().toString());
        }
        if (request.accessPolicyUrl() != null) {
            builder.setAccessPolicyUrl(request.accessPolicyUrl().toString());
        }

        return builder.build();
    }

    default UpdateSourceRequest toUpdateSourceRequest(UUID sourceId, SourceUpdateRequest request) {
        UpdateSourceRequest.Builder builder = UpdateSourceRequest.newBuilder()
                .setSourceId(sourceId.toString())
                .setPublisherId(request.publisherId().toString())
                .setConnectorType(request.connectorType())
                .setSourceKey(request.sourceKey())
                .setName(request.name());

        if (request.sourceUrl() != null) {
            builder.setSourceUrl(request.sourceUrl().toString());
        }

        return builder.build();
    }
}
