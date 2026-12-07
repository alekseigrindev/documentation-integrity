package io.github.alekseigrindev.documentationintegrity.api.ingestion.source;

import io.github.alekseigrindev.documentationintegrity.api.web.admin.source.SourceRegistrationRequest;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.source.SourceRegistrationResult;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.source.SourceResponse;
import io.github.alekseigrindev.documentationintegrity.api.web.admin.source.SourceUpdateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ApiSourceService {

    private final ApiSourceClient apiSourceClient;

    public List<SourceResponse> getAll() {
        return apiSourceClient.getAll();
    }

    public SourceRegistrationResult registerSource(SourceRegistrationRequest request) {
        return apiSourceClient.registerSource(request);
    }

    public SourceResponse updateSource(UUID sourceId, SourceUpdateRequest request) {
        return apiSourceClient.updateSource(sourceId, request);
    }
}
