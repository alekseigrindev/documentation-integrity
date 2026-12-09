package io.github.alekseigrindev.documentationintegrity.api.web.admin.connector;

import io.github.alekseigrindev.documentationintegrity.api.ingestion.connector.ApiConnectorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/connectors")
public class ConnectorAdminController {

    private final ApiConnectorService service;

    @GetMapping
    public ResponseEntity<List<ConnectorResponse>> getConnectorTypes() {
        List<ConnectorResponse> connectors = service.getAll();
        return ResponseEntity.status(HttpStatus.OK).body(connectors);
    }

}
