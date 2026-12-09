package io.github.alekseigrindev.documentationintegrity.api.ingestion.connector;

import io.github.alekseigrindev.documentationintegrity.api.web.admin.connector.ConnectorResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApiConnectorService {

    private final ApiConnectorClient client;

    public List<ConnectorResponse> getAll() {
        return client.getAll();
    }
}
