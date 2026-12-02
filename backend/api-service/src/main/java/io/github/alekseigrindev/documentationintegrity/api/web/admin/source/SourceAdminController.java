package io.github.alekseigrindev.documentationintegrity.api.web.admin.source;

import io.github.alekseigrindev.documentationintegrity.api.ingestion.source.ApiSourceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/admin/sources")
public class SourceAdminController {

    private final ApiSourceService apiSourceService;

    @GetMapping
    public ResponseEntity<List<SourceResponse>> getAll() {
        return ResponseEntity.ok(apiSourceService.getAll());
    }

}
