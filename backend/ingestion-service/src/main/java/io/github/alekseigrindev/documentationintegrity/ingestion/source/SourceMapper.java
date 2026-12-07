package io.github.alekseigrindev.documentationintegrity.ingestion.source;

import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.RegisterSourceRequest;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.UpdateSourceRequest;
import io.github.alekseigrindev.documentationintegrity.ingestion.command.SourceRegistration;
import io.github.alekseigrindev.documentationintegrity.ingestion.command.SourceUpdate;
import io.github.alekseigrindev.documentationintegrity.ingestion.connector.ConnectorType;
import org.mapstruct.Mapper;

import java.net.URI;

@Mapper(componentModel = "spring")
public interface SourceMapper {

    SourceRegistration toSourceRegistration(RegisterSourceRequest request);

    SourceUpdate toSourceUpdate(UpdateSourceRequest request);

    default io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.Source toProto(Source source) {
        io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.Source.Builder builder =
                io.github.alekseigrindev.documentationintegrity.contracts.ingestion.source.v1.Source.newBuilder()
                        .setId(source.getId().toString())
                        .setPublisherId(source.getPublisher().getId().toString())
                        .setConnectorType(source.getConnectorType().getAlias())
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

    default ConnectorType toConnectorType(String alias) {
        return ConnectorType.fromAlias(alias);
    }

    default URI toUri(String value) {
        return value == null ? null : URI.create(value);
    }
}
