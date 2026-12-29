package io.github.alekseigrindev.documentationintegrity.ingestion.synchronization;

import io.github.alekseigrindev.documentationintegrity.ingestion.connector.AcquiredDocument;
import io.github.alekseigrindev.documentationintegrity.ingestion.connector.SourceScanner;
import io.github.alekseigrindev.documentationintegrity.ingestion.importing.DocumentImportService;
import io.github.alekseigrindev.documentationintegrity.ingestion.importing.DocumentStateResult;
import io.github.alekseigrindev.documentationintegrity.ingestion.run.IngestionRun;
import io.github.alekseigrindev.documentationintegrity.ingestion.run.IngestionRunChangeCounts;
import io.github.alekseigrindev.documentationintegrity.ingestion.run.IngestionRunService;
import io.github.alekseigrindev.documentationintegrity.ingestion.source.Source;
import io.github.alekseigrindev.documentationintegrity.ingestion.importing.ImportOutcome;
import io.github.alekseigrindev.documentationintegrity.ingestion.source.SourceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.IntStream;

/**
 * Synchronizes all supported documents belonging to one registered source.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SourceSynchronizationService {

    private final SourceService sourceService;
    private final IngestionRunService ingestionRunService;
    private final DocumentImportService documentImportService;
    private final List<SourceScanner> sourceScanners;

    @Transactional
    public IngestionRun synchronize(UUID runId) {
        IngestionRun ingestionRun = ingestionRunService.get(runId);
        Source source = sourceService.get(ingestionRun.getSourceId());

        try (Stream<AcquiredDocument> documents = scannerFor(source).scan(source)) {
            List<AcquiredDocument> scannedDocuments = documents.toList();

            log.info(
                    "Synchronizing Source {} containing {} documents",
                    source.getId(),
                    scannedDocuments.size()
            );

            List<DocumentStateResult> retainedDocumentResults =
                    IntStream.range(0, scannedDocuments.size())
                            .mapToObj(index -> {
                                DocumentStateResult result =
                                        documentImportService.importAcquiredDocument(
                                                source,
                                                scannedDocuments.get(index)
                                        );

                                int completedDocuments = index + 1;

                                if (completedDocuments == 1
                                        || completedDocuments % 10 == 0
                                        || completedDocuments
                                        == scannedDocuments.size()) {

                                    log.info(
                                            "Source {} progress: document {}/{}, outcome {}",
                                            source.getId(),
                                            completedDocuments,
                                            scannedDocuments.size(),
                                            result.outcome()
                                    );
                                }
                                return result;
                            })
                            .toList();

            Set<UUID> retainedDocumentIds = retainedDocumentResults.stream()
                    .map(documentStateResult -> documentStateResult.document().getId())
                    .collect(Collectors.toSet());

            long removedDocumentCount = documentImportService.removeDocumentsMissingFromScan(source, retainedDocumentIds);

            IngestionRunChangeCounts changeCounts = new IngestionRunChangeCounts(
                    retainedDocumentResults.stream().filter(documentStateResult -> documentStateResult.outcome() == ImportOutcome.CREATED).count(),
                    retainedDocumentResults.stream().filter(documentStateResult -> documentStateResult.outcome() == ImportOutcome.UPDATED).count(),
                    removedDocumentCount
            );

            ingestionRunService.succeed(runId, changeCounts);
            return ingestionRunService.get(runId);
        } catch (RuntimeException exception) {
            ingestionRunService.fail(runId, exception);
            throw exception;
        }
    }

    private SourceScanner scannerFor(Source source) {
        return sourceScanners.stream()
                .filter(scanner -> scanner.connectorType() == source.getConnectorType())
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "No source scanner is registered for connector type: "
                                + source.getConnectorType()
                ));
    }
}