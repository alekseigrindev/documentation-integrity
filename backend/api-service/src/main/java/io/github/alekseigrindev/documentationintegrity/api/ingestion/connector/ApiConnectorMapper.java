package io.github.alekseigrindev.documentationintegrity.api.ingestion.connector;

import io.github.alekseigrindev.documentationintegrity.api.web.admin.connector.ConnectorResponse;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.connector.v1.Connector;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ApiConnectorMapper {
    ConnectorResponse toConnectorResponse(Connector connector);
}
