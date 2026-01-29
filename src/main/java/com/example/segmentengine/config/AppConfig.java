package com.example.segmentengine.config;

import com.example.segmentengine.metrics.MetricsRegistry;
import com.example.segmentengine.optimizer.Optimizer;
import com.example.segmentengine.parser.SegmentParser;
import com.example.segmentengine.planner.PlanBuilder;
import com.example.segmentengine.planner.SpecificationBuilder;
import com.example.segmentengine.engine.SegmentEvaluationEngine;
import com.example.segmentengine.storage.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public SegmentParser segmentParser() {
        return new SegmentParser();
    }

    @Bean
    public Optimizer optimizer() {
        return new Optimizer();
    }

    @Bean
    public PlanBuilder planBuilder() {
        return new PlanBuilder();
    }

    @Bean
    public SpecificationBuilder specificationBuilder() {
        return new SpecificationBuilder();
    }

    @Bean
    public MetricsRegistry metricsRegistry() {
        return new MetricsRegistry();
    }

    @Bean
    public SegmentEvaluationEngine segmentEvaluationEngine(SegmentParser parser,
                                                           Optimizer optimizer,
                                                           PlanBuilder planBuilder,
                                                           SpecificationBuilder specificationBuilder,
                                                           UserRepository userRepository,
                                                           MetricsRegistry metricsRegistry) {
        return new SegmentEvaluationEngine(parser, optimizer, planBuilder, specificationBuilder, userRepository, metricsRegistry);
    }
}
