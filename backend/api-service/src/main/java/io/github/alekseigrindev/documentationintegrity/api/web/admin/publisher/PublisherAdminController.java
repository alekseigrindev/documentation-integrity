package io.github.alekseigrindev.documentationintegrity.api.web.admin.publisher;

import io.github.alekseigrindev.documentationintegrity.api.ingestion.publisher.ApiPublisherService;
import io.github.alekseigrindev.documentationintegrity.contracts.ingestion.publisher.v1.RegisterPublisherResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin/publishers")
@RequiredArgsConstructor
public class PublisherAdminController {

    private final ApiPublisherService publisherService;

    @GetMapping
    public ResponseEntity<List<PublisherResponse>> getAll() {
        return ResponseEntity.ok(publisherService.getAll());
    }

    @PostMapping
    public ResponseEntity<PublisherResponse> create(
            @Valid @RequestBody PublisherRegistrationRequest request
    ) {
        PublisherRegistrationResult result = publisherService.registerPublisher(request);
        HttpStatus status = result.created() ? HttpStatus.CREATED : HttpStatus.OK;
        return ResponseEntity.status(status).body(result.publisher());
    }

    @PutMapping("/{publisherId}")
    public ResponseEntity<PublisherResponse> update(
            @PathVariable UUID publisherId,
            @Valid @RequestBody PublisherUpdateRequest request
    ) {
        PublisherResponse response = publisherService.updatePublisher(
                publisherId,
                request
        );
        return ResponseEntity.ok(response);
    }
}
