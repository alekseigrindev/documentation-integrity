package io.github.alekseigrindev.documentationintegrity.api.ingestion.source;

import io.github.alekseigrindev.documentationintegrity.api.web.admin.source.SourceResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApiSourceService {

    private final ApiSourceClient apiSourceClient;

    public List<SourceResponse> getAll() {
        return apiSourceClient.getAll();
    }
}
