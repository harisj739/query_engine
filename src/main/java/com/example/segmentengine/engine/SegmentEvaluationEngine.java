package com.example.segmentengine.engine;

import com.example.segmentengine.ast.Node;
import com.example.segmentengine.metrics.MetricsRegistry;
import com.example.segmentengine.model.User;
import com.example.segmentengine.optimizer.Optimizer;
import com.example.segmentengine.parser.SegmentParser;
import com.example.segmentengine.parser.SemanticException;
import com.example.segmentengine.planner.PlanBuilder;
import com.example.segmentengine.planner.PlanNode;
import com.example.segmentengine.planner.SpecificationBuilder;
import com.example.segmentengine.storage.UserRepository;
import com.fasterxml.jackson.databind.JsonNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SegmentEvaluationEngine {
    private static final Logger logger = LoggerFactory.getLogger(SegmentEvaluationEngine.class);

    private final SegmentParser parser;
    private final Optimizer optimizer;
    private final PlanBuilder planBuilder;
    private final SpecificationBuilder specificationBuilder;
    private final UserRepository userRepository;
    private final MetricsRegistry metricsRegistry;

    public SegmentEvaluationEngine(SegmentParser parser,
                                   Optimizer optimizer,
                                   PlanBuilder planBuilder,
                                   SpecificationBuilder specificationBuilder,
                                   UserRepository userRepository,
                                   MetricsRegistry metricsRegistry) {
        this.parser = parser;
        this.optimizer = optimizer;
        this.planBuilder = planBuilder;
        this.specificationBuilder = specificationBuilder;
        this.userRepository = userRepository;
        this.metricsRegistry = metricsRegistry;
    }

    public List<SegmentEvaluationOutcome> evaluateAll(List<JsonNode> segments, EvaluationMode mode) {
        List<User> users = Collections.emptyList();
        if (mode == EvaluationMode.MEMORY || mode == EvaluationMode.BOTH) {
            users = userRepository.findAll();
        }

        List<SegmentEvaluationOutcome> outcomes = new ArrayList<>();
        for (JsonNode segment : segments) {
            outcomes.add(evaluateSegment(segment, mode, users));
        }
        return outcomes;
    }

    private SegmentEvaluationOutcome evaluateSegment(JsonNode segment, EvaluationMode mode, List<User> users) {
        long compileStart = System.nanoTime();
        Node parsed;
        try {
            parsed = parser.parse(segment);
        } catch (SemanticException ex) {
            logger.warn("Semantic error while parsing segment: {}", ex.getMessage());
            throw ex;
        }
        Node optimized = optimizer.optimize(parsed);
        PlanNode plan = planBuilder.build(optimized);
        Specification<User> specification = specificationBuilder.build(optimized);
        long compilationNanos = System.nanoTime() - compileStart;
        metricsRegistry.recordCompilation(compilationNanos);

        List<Long> matchedDb = Collections.emptyList();
        long dbNanos = 0;
        if (mode == EvaluationMode.DB || mode == EvaluationMode.BOTH) {
            long start = System.nanoTime();
            matchedDb = userRepository.findAll(specification)
                    .stream()
                    .map(User::getId)
                    .toList();
            dbNanos = System.nanoTime() - start;
            metricsRegistry.recordEvaluation(dbNanos, matchedDb.size());
        }

        List<Long> matchedMemory = Collections.emptyList();
        long memNanos = 0;
        if (mode == EvaluationMode.MEMORY || mode == EvaluationMode.BOTH) {
            long start = System.nanoTime();
            matchedMemory = users.stream()
                    .filter(plan::evaluate)
                    .map(User::getId)
                    .toList();
            memNanos = System.nanoTime() - start;
            metricsRegistry.recordEvaluation(memNanos, matchedMemory.size());
        }

        return new SegmentEvaluationOutcome(matchedDb, matchedMemory, compilationNanos, dbNanos, memNanos);
    }
}
