package com.example.segmentengine.api;

import com.example.segmentengine.api.dto.SegmentEvaluationRequest;
import com.example.segmentengine.api.dto.SegmentEvaluationResponse;
import com.example.segmentengine.api.dto.SegmentEvaluationResult;
import com.example.segmentengine.engine.EvaluationMode;
import com.example.segmentengine.engine.SegmentEvaluationEngine;
import com.example.segmentengine.engine.SegmentEvaluationOutcome;
import com.example.segmentengine.metrics.MetricsRegistry;
import com.example.segmentengine.metrics.MetricsSnapshot;
import com.example.segmentengine.parser.SemanticException;
import com.fasterxml.jackson.databind.JsonNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class SegmentController {
    private static final Logger logger = LoggerFactory.getLogger(SegmentController.class);

    private final SegmentEvaluationEngine evaluationEngine;
    private final MetricsRegistry metricsRegistry;

    public SegmentController(SegmentEvaluationEngine evaluationEngine, MetricsRegistry metricsRegistry) {
        this.evaluationEngine = evaluationEngine;
        this.metricsRegistry = metricsRegistry;
    }

    @PostMapping("/segments/evaluate")
    public SegmentEvaluationResponse evaluateSegments(@RequestBody SegmentEvaluationRequest request) {
        List<JsonNode> segments = request.getSegments();
        if (segments == null || segments.isEmpty()) {
            throw new SemanticException("At least one segment definition is required");
        }
        EvaluationMode mode = request.getMode() == null ? EvaluationMode.BOTH : request.getMode();

        List<SegmentEvaluationOutcome> outcomes = evaluationEngine.evaluateAll(segments, mode);
        List<SegmentEvaluationResult> results = new ArrayList<>();
        for (int i = 0; i < outcomes.size(); i++) {
            SegmentEvaluationOutcome outcome = outcomes.get(i);
            results.add(new SegmentEvaluationResult(
                    i,
                    outcome.getMatchedIdsDb(),
                    outcome.getMatchedIdsMemory(),
                    nanosToMs(outcome.getCompilationNanos()),
                    nanosToMs(outcome.getEvaluationNanosDb()),
                    nanosToMs(outcome.getEvaluationNanosMemory())
            ));
        }
        MetricsSnapshot snapshot = metricsRegistry.snapshot();
        return new SegmentEvaluationResponse(results, snapshot);
    }

    @GetMapping("/metrics")
    public MetricsSnapshot metrics() {
        return metricsRegistry.snapshot();
    }

    @ExceptionHandler(SemanticException.class)
    public ResponseEntity<String> handleSemanticException(SemanticException ex) {
        logger.info("Semantic error: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }

    private long nanosToMs(long nanos) {
        return nanos / 1_000_000;
    }
}
