package com.example.segmentengine.metrics;

public class MetricsSnapshot {
    private final long compilationCount;
    private final long evaluationCount;
    private final long totalCompilationNanos;
    private final long totalEvaluationNanos;
    private final long totalMatched;

    public MetricsSnapshot(long compilationCount,
                           long evaluationCount,
                           long totalCompilationNanos,
                           long totalEvaluationNanos,
                           long totalMatched) {
        this.compilationCount = compilationCount;
        this.evaluationCount = evaluationCount;
        this.totalCompilationNanos = totalCompilationNanos;
        this.totalEvaluationNanos = totalEvaluationNanos;
        this.totalMatched = totalMatched;
    }

    public long getCompilationCount() {
        return compilationCount;
    }

    public long getEvaluationCount() {
        return evaluationCount;
    }

    public long getTotalCompilationNanos() {
        return totalCompilationNanos;
    }

    public long getTotalEvaluationNanos() {
        return totalEvaluationNanos;
    }

    public long getTotalMatched() {
        return totalMatched;
    }
}
