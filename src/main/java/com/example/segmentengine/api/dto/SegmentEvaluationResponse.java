package com.example.segmentengine.api.dto;

import com.example.segmentengine.metrics.MetricsSnapshot;

import java.util.List;

public class SegmentEvaluationResponse {
    private List<SegmentEvaluationResult> results;
    private MetricsSnapshot aggregateMetrics;

    public SegmentEvaluationResponse() {
    }

    public SegmentEvaluationResponse(List<SegmentEvaluationResult> results, MetricsSnapshot aggregateMetrics) {
        this.results = results;
        this.aggregateMetrics = aggregateMetrics;
    }

    public List<SegmentEvaluationResult> getResults() {
        return results;
    }

    public MetricsSnapshot getAggregateMetrics() {
        return aggregateMetrics;
    }
}
