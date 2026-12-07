package io.github.alekseigrindev.documentationintegrity.api.web.admin.source;

import io.github.alekseigrindev.documentationintegrity.api.ingestion.source.ApiSourceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/admin/sources")
public class SourceAdminController {

    private final ApiSourceService apiSourceService;

    @GetMapping
    public ResponseEntity<List<SourceResponse>> getAll() {
        return ResponseEntity.ok(apiSourceService.getAll());
    }

    @PostMapping
    public ResponseEntity<SourceResponse> register(
            @Valid @RequestBody SourceRegistrationRequest request
    ) {
        SourceRegistrationResult result = apiSourceService.registerSource(request);
        HttpStatus status = result.created() ? HttpStatus.CREATED : HttpStatus.OK;
        return ResponseEntity.status(status).body(result.source());
    }


    @PutMapping("/{sourceId}")
    public ResponseEntity<SourceResponse> update(
            @PathVariable UUID sourceId,
            @Valid @RequestBody SourceUpdateRequest request
    ) {
        SourceResponse response = apiSourceService.updateSource(sourceId, request);
        return ResponseEntity.ok(response);
    }
}
