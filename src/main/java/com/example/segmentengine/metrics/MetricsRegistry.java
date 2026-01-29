package com.example.segmentengine.metrics;

import java.util.concurrent.atomic.AtomicLong;

public class MetricsRegistry {
    private final AtomicLong compilationCount = new AtomicLong();
    private final AtomicLong evaluationCount = new AtomicLong();
    private final AtomicLong totalCompilationNanos = new AtomicLong();
    private final AtomicLong totalEvaluationNanos = new AtomicLong();
    private final AtomicLong totalMatched = new AtomicLong();

    public void recordCompilation(long nanos) {
        compilationCount.incrementAndGet();
        totalCompilationNanos.addAndGet(nanos);
    }

    public void recordEvaluation(long nanos, long matched) {
        evaluationCount.incrementAndGet();
        totalEvaluationNanos.addAndGet(nanos);
        totalMatched.addAndGet(matched);
    }

    public MetricsSnapshot snapshot() {
        return new MetricsSnapshot(
                compilationCount.get(),
                evaluationCount.get(),
                totalCompilationNanos.get(),
                totalEvaluationNanos.get(),
                totalMatched.get()
        );
    }
}
